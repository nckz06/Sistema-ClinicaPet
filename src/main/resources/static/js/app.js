const API = '/clinica/api';
let token = sessionStorage.getItem('clinica_token');
let currentEntity = null;
let editingId = null;
const cache = { tutores: [], pets: [], funcionarios: [] };

function headers(json = false) {
    const h = token ? { 'Authorization': 'Bearer ' + token } : {};
    if (json) h['Content-Type'] = 'application/json';
    return h;
}

async function api(path, options = {}) {
    const response = await fetch(API + path, { ...options, headers: { ...headers(!!options.body), ...(options.headers || {}) } });
    if (!response.ok) {
        let message = 'Não foi possível concluir a operação.';
        try { const data = await response.json(); message = data.detail || data.message || message; } catch (_) { }
        throw new Error(message);
    }
    if (response.status === 204) return null;
    return response.json();
}

function escapeHtml(value = '') {
    return String(value).replace(/[&<>'"]/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', "'": '&#39;', '"': '&quot;' }[c]));
}

function toast(message) {
    const el = document.getElementById('toast');
    el.textContent = message;
    el.classList.add('show');
    setTimeout(() => el.classList.remove('show'), 3000);
}

async function login(event) {
    event.preventDefault();
    document.getElementById('login-error').style.display = 'none';
    try {
        const response = await fetch('/clinica/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                email: document.getElementById('email').value,
                password: document.getElementById('password').value
            })
        });
        if (!response.ok) throw new Error();
        const data = await response.json();
        token = data.accessToken;
        sessionStorage.setItem('clinica_token', token);
        sessionStorage.setItem('clinica_email', data.email);
        sessionStorage.setItem('clinica_roles', data.roles || '');
        showApp(data.email, data.roles || '');
    } catch (_) {
        document.getElementById('login-error').style.display = 'block';
    }
}

function showApp(email, roles = '') {
    document.getElementById('login-screen').style.display = 'none';
    document.getElementById('app').style.display = 'block';
    
    const roleLabel = {
        ROLE_ADMIN: 'Administrador', ROLE_RECEPCAO: 'Recepção',
        ROLE_PROFISSIONAL: 'Profissional', ROLE_USER: 'Tutor'
    };
    document.getElementById('user-role').textContent = roleLabel[roles] || 'Usuário';
    
    if (roles === 'ROLE_USER') {
        loadTutorAccount();
    } else {
        loadAll();
    }

    const name = email ? email.split('@')[0].replace(/[._]/g, ' ') : 'Usuário';
    document.getElementById('user-name').textContent = name.replace(/\b\w/g, c => c.toUpperCase());
    document.getElementById('avatar').textContent = name.charAt(0).toUpperCase();
}

document.getElementById('login-form').addEventListener('submit', login);
document.getElementById('password-toggle').addEventListener('click', () => {
    const input = document.getElementById('password');
    input.type = input.type === 'password' ? 'text' : 'password';
});
document.getElementById('logout').addEventListener('click', () => {
    sessionStorage.removeItem('clinica_token');
    sessionStorage.removeItem('clinica_email');
    location.reload();
});

document.getElementById('show-register').addEventListener('click', () => {
    document.getElementById('login-form').style.display = 'none';
    document.getElementById('register-form').style.display = 'block';
});

document.getElementById('show-login').addEventListener('click', () => {
    document.getElementById('register-form').style.display = 'none';
    document.getElementById('login-form').style.display = 'block';
});

document.getElementById('register-form').addEventListener('submit', async event => {
    event.preventDefault();
    const form = new FormData(event.target);
    const tutor = {
        nome: form.get('nome'), cpf: form.get('cpf'), email: form.get('email'),
        telefone: form.get('telefone'), password: form.get('password'), endereco: form.get('endereco')
    };
    const error = document.getElementById('register-error');
    error.style.display = 'none';
    try {
        const response = await fetch('/clinica/api/tutores/cadastro', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(tutor)
        });
        if (!response.ok) throw new Error('Não foi possível concluir o cadastro. Verifique os dados informados.');
        document.getElementById('register-form').reset();
        document.getElementById('register-form').style.display = 'none';
        document.getElementById('login-form').style.display = 'block';
        document.getElementById('email').value = tutor.email;
        document.getElementById('password').value = tutor.password;
        toast('Cadastro realizado! Entre com seu e-mail e senha.');
    } catch (e) {
        error.textContent = e.message;
        error.style.display = 'block';
    }
});

if (token) showApp(
    sessionStorage.getItem('clinica_email') || 'Usuário',
    sessionStorage.getItem('clinica_roles') || ''
);

document.querySelectorAll('.nav-btn[data-section]').forEach(btn => btn.addEventListener('click', () => {
    document.querySelectorAll('.nav-btn').forEach(b => b.classList.remove('active'));
    btn.classList.add('active');
    document.querySelectorAll('.section').forEach(s => s.classList.remove('active'));
    document.getElementById('section-' + btn.dataset.section).classList.add('active');
    document.getElementById('sidebar').classList.remove('open');
}));

document.getElementById('menu-mobile').addEventListener('click', () => {
    document.getElementById('sidebar').classList.toggle('open');
});

async function loadAll() {
    await Promise.all([loadTutors(), loadPets(), loadFuncionarios()]);
}

async function loadTutors() {
    try { cache.tutores = await api('/tutores'); } catch (_) { cache.tutores = []; }
    renderTutors(cache.tutores);
}

async function loadPets() {
    try { cache.pets = await api('/pets'); } catch (_) { cache.pets = []; }
    renderPets(cache.pets);
}

async function loadFuncionarios() {
    try { cache.funcionarios = await api('/funcionarios'); } catch (_) { cache.funcionarios = []; }
    renderFuncionarios(cache.funcionarios);
}

function renderTutors(rows) {
    document.getElementById('tbody-tutores').innerHTML = rows.length ? rows.map(x => `<tr><td><strong>${escapeHtml(x.nome)}</strong></td><td>${escapeHtml(x.cpf)}</td><td>${escapeHtml(x.email)}</td><td>${escapeHtml(x.telefone)}</td><td>${escapeHtml(x.endereco)}</td><td><div class="actions"><button class="icon-btn" title="Editar" onclick="editEntity('tutores',${x.id})">✎</button><button class="icon-btn delete" title="Excluir" onclick="deleteEntity('tutores',${x.id})">🗑</button></div></td></tr>`).join('') : '<tr><td colspan="6" class="empty">Nenhum tutor encontrado</td></tr>';
}

function renderPets(rows) {
    document.getElementById('tbody-pets').innerHTML = rows.length ? rows.map(x => `<tr><td><strong>${escapeHtml(x.nome)}</strong></td><td>${escapeHtml(x.especie)}</td><td>${escapeHtml(x.raca)}</td><td>${escapeHtml(x.sexo)}</td><td>${escapeHtml(x.peso)} kg</td><td>${escapeHtml(x.tutor?.nome || '-')}</td><td><div class="actions"><button class="icon-btn" title="Editar" onclick="editEntity('pets',${x.id})">✎</button><button class="icon-btn delete" title="Excluir" onclick="deleteEntity('pets',${x.id})">🗑</button></div></td></tr>`).join('') : '<tr><td colspan="7" class="empty">Nenhum pet encontrado</td></tr>';
}

function renderFuncionarios(rows) {
    document.getElementById('tbody-funcionarios').innerHTML = rows.length ? rows.map(x => `<tr><td><strong>${escapeHtml(x.nome)}</strong></td><td>${escapeHtml(x.email)}</td><td>${escapeHtml(x.telefone)}</td><td>${escapeHtml(x.cargo)}</td><td>${escapeHtml(x.tipoAcesso)}</td><td>${escapeHtml(x.unidade)}</td><td><div class="actions"><button class="icon-btn" title="Editar" onclick="editEntity('funcionarios',${x.id})">✎</button><button class="icon-btn delete" title="Excluir" onclick="deleteEntity('funcionarios',${x.id})">🗑</button></div></td></tr>`).join('') : '<tr><td colspan="7" class="empty">Nenhum funcionário encontrado</td></tr>';   
}

document.querySelectorAll('[data-search]').forEach(input => input.addEventListener('input', () => {
    const key = input.dataset.search;
    const term = input.value.toLowerCase();
    const filtered = cache[key].filter(x => JSON.stringify(x).toLowerCase().includes(term));
    if (key === 'tutores') renderTutors(filtered);
    if (key === 'pets') renderPets(filtered);
    if (key === 'funcionarios') renderFuncionarios(filtered);
}));

const field = (name, label, type = 'text', options = null, full = false) => `<div class="field" ${full ? 'style="grid-column:1/-1"' : ''}><label>${label}</label>${options ? `<select name="${name}" required>${options.map(o => `<option value="${o.value}">${o.label}</option>`).join('')}</select>` : `<input name="${name}" type="${type}" required>`}</div>`;

function openModal(entity, id = null) {
    currentEntity = entity;
    editingId = id;
    const data = id ? (cache[entity].find(x => x.id === id) || {}) : {};
    
    const titles = { tutores: 'Novo tutor', pets: 'Novo pet', funcionarios: 'Novo funcionário' };
    document.getElementById('modal-title').textContent = id ? 'Editar registro' : titles[entity];
    let html = '';
    
    if (entity === 'tutores') html = field('nome', 'Nome completo') + field('cpf', 'CPF') + field('email', 'E-mail', 'email') + field('telefone', 'Telefone') + field('endereco', 'Endereço', 'text', null, true);
    
    if (entity === 'pets') html = field('nome', 'Nome do pet') + field('especie', 'Espécie') + field('raca', 'Raça') + field('sexo', 'Sexo', 'text', [{ value: 'MACHO', label: 'Macho' }, { value: 'FEMEA', label: 'Fêmea' }]) + field('statusReprodutivo', 'Status reprodutivo', 'text', [{ value: 'ATIVO', label: 'Não Castrado' }, { value: 'CASTRADO', label: 'Castrado' }]) + field('peso', 'Peso (kg)', 'number') + field('tutorId', 'Tutor', 'text', cache.tutores.map(t => ({ value: t.id, label: t.nome })), true);
    
    if (entity === 'funcionarios') html = field('nome', 'Nome completo') + field('email', 'E-mail', 'email') + field('cpf', 'CPF') + field('telefone', 'Telefone') + field('cargo', 'Cargo') + field('unidade', 'Unidade') + field('crmv', 'CRMV', 'text', null, true);
    document.getElementById('form-fields').innerHTML = html;
    const form = document.getElementById('entity-form');
    [...form.elements].forEach(el => {
        if (!el.name) return;
        let value = data[el.name];
        if (el.name === 'tutorId') value = data.tutor?.id;
        if (value !== undefined && value !== null) el.value = value;
    });
    document.getElementById('modal-backdrop').classList.add('open');
}

function closeModal() {
    document.getElementById('modal-backdrop').classList.remove('open');
    editingId = null;
}

document.querySelectorAll('[data-create]').forEach(b => b.addEventListener('click', () => openModal(b.dataset.create)));
document.getElementById('modal-close').addEventListener('click', closeModal);
document.getElementById('modal-cancel').addEventListener('click', closeModal);

function editEntity(entity, id) { openModal(entity, id); }

async function deleteEntity(entity, id) {
    if (!confirm('Deseja realmente excluir este registro?')) return;
    try {
        await api(`/${entity}/id/${id}`, { method: 'DELETE' });
        toast('Registro excluído com sucesso.');
        await ({ tutores: loadTutors, pets: loadPets, funcionarios: loadFuncionarios }[entity])();
    } catch (e) { toast(e.message || 'Não foi possível excluir o registro.'); }
}

document.getElementById('entity-form').addEventListener('submit', async event => {
    event.preventDefault();
    if (currentEntity === 'agendamentos') {
        const form = new FormData(event.target);
        const roleTutorId = sessionStorage.getItem('clinica_roles') === 'ROLE_USER'
            ? cache.tutores.find(item => item.email === sessionStorage.getItem('clinica_email'))?.id
            : null;
        const selectedTutorId = roleTutorId || form.get('tutorId');
        const tutor = cache.tutores.find(item => item.id == selectedTutorId);
        const pet = cache.pets.find(item => item.id == form.get('petId'));
        if (!tutor || !pet) { toast('Selecione um tutor e um pet vinculados.'); return; }
        const appointment = {
            id: editingId || Date.now(), date: form.get('date'), time: form.get('time'),
            tutorId: Number(form.get('tutorId')), tutorName: tutor.nome,
            petId: Number(form.get('petId')), petName: pet.nome,
            description: form.get('description')
        };
        const appointments = editingId
            ? calendar.appointments.map(item => item.id === editingId ? appointment : item)
            : [...calendar.appointments, appointment];
        calendar.save(appointments);
        closeModal();
        toast(editingId ? 'Consulta atualizada com sucesso.' : 'Consulta agendada com sucesso.');
        return;
    }

    const form = new FormData(event.target);
    const payload = {};
    for (const [key, value] of form.entries()) payload[key] = value;
    if (currentEntity === 'pets') {
        const tutorId = payload.tutorId;
        payload.tutor = tutorId ? cache.tutores.find(t => t.id == tutorId) || { id: Number(tutorId) } : null;
        payload.peso = Number(payload.peso);
        delete payload.tutorId;
    }
    try {
        const path = `/${currentEntity}${editingId ? '/id/' + editingId : ''}`;
        await api(path, { method: editingId ? 'PUT' : 'POST', body: JSON.stringify(payload) });
        closeModal();
        toast(editingId ? 'Registro atualizado com sucesso.' : 'Registro cadastrado com sucesso.');
        await ({ tutores: loadTutors, pets: loadPets, funcionarios: loadFuncionarios }[currentEntity])();
    } catch (e) { toast(e.message || 'Não foi possível salvar o registro.'); }
});

const calendar = {
    date: new Date(),
    appointments: JSON.parse(localStorage.getItem('clinica_agendamentos') || '[]'),
    init() {
        this.render();
        document.getElementById('calendar-prev').addEventListener('click', () => this.changeMonth(-1));
        document.getElementById('calendar-next').addEventListener('click', () => this.changeMonth(1));
        document.getElementById('calendar-add').addEventListener('click', () => openAppointmentModal(toDateKey(new Date())));
    },
    changeMonth(delta) {
        this.date = new Date(this.date.getFullYear(), this.date.getMonth() + delta, 1);
        this.render();
    },
    render() {
        const year = this.date.getFullYear();
        const month = this.date.getMonth();
        const names = ['Janeiro', 'Fevereiro', 'Março', 'Abril', 'Maio', 'Junho', 'Julho', 'Agosto', 'Setembro', 'Outubro', 'Novembro', 'Dezembro'];
        document.getElementById('calendar-title').textContent = `${names[month]} ${year}`;
        const first = new Date(year, month, 1);
        const gridStart = new Date(year, month, 1 - first.getDay());
        let html = '';
        for (let i = 0; i < 42; i++) {
            const day = new Date(gridStart);
            day.setDate(gridStart.getDate() + i);
            const key = toDateKey(day);
            const outside = day.getMonth() !== month;
            const today = key === toDateKey(new Date());
            const items = this.appointments.filter(item => item.date === key).sort((a, b) => a.time.localeCompare(b.time));
            html += `<div class="calendar-day ${outside ? 'outside' : ''} ${today ? 'today' : ''}"><div class="day-number">${day.getDate()}</div><button class="day-button" type="button" title="Agendar consulta" data-date="${key}" aria-label="Agendar em ${key}"></button><div class="day-appointments">${items.map(item => `<button type="button" class="appointment-chip" data-appointment="${item.id}" title="Editar consulta"><strong>${escapeHtml(item.time)} · ${escapeHtml(item.petName)}</strong><span>${escapeHtml(item.tutorName)}</span></button>`).join('')}</div></div>`;
        }
        document.getElementById('calendar-grid').innerHTML = html;
        document.querySelectorAll('.day-button').forEach(button => button.addEventListener('click', () => openAppointmentModal(button.dataset.date)));
        document.querySelectorAll('[data-appointment]').forEach(button => button.addEventListener('click', event => {
            event.stopPropagation();
            openAppointmentModal(null, Number(button.dataset.appointment));
        }));
    },
    save(appointments) {
        this.appointments = appointments;
        localStorage.setItem('clinica_agendamentos', JSON.stringify(appointments));
        this.render();
    }
};

function toDateKey(date) {
    const y = date.getFullYear();
    const m = String(date.getMonth() + 1).padStart(2, '0');
    const d = String(date.getDate()).padStart(2, '0');
    return `${y}-${m}-${d}`;
}

function openAppointmentModal(date = null, appointmentId = null) {
    currentEntity = 'agendamentos';
    editingId = appointmentId;
    const appointment = appointmentId ? calendar.appointments.find(item => item.id === appointmentId) : null;
    document.getElementById('modal-title').textContent = appointment ? 'Editar consulta' : 'Nova consulta';
    const tutorOptions = cache.tutores.map(tutor => ({ value: tutor.id, label: tutor.nome }));
    const html = field('date', 'Data', 'date') + field('time', 'Horário', 'time') + field('tutorId', 'Tutor', 'text', tutorOptions) + field('petId', 'Pet', 'text', cache.pets.map(pet => ({ value: pet.id, label: pet.nome }))) + field('description', 'Motivo da consulta', 'text', null, true);
    document.getElementById('form-fields').innerHTML = html;
    const form = document.getElementById('entity-form');
    form.elements.date.value = appointment?.date || date || toDateKey(new Date());
    form.elements.time.value = appointment?.time || '09:00';
    form.elements.description.value = appointment?.description || '';
    form.elements.tutorId.value = appointment?.tutorId || '';
    form.elements.petId.value = appointment?.petId || '';

    const roles = sessionStorage.getItem('clinica_roles') || '';
    if (roles === 'ROLE_USER') {
        const email = sessionStorage.getItem('clinica_email') || '';
        const tutor = cache.tutores.find(item => item.email === email);
        if (tutor) {
            form.elements.tutorId.value = tutor.id;
            form.elements.tutorId.disabled = true;
            const tutorPets = tutor.pets || [];
            form.elements.petId.innerHTML = tutorPets.length
                ? tutorPets.map(pet => `<option value="${pet.id}">${escapeHtml(pet.nome)}</option>`).join('')
                : '<option value="">Nenhum pet vinculado</option>';
        }
    }

    form.elements.tutorId.addEventListener('change', () => {
        const tutorId = Number(form.elements.tutorId.value);
        const tutorPets = cache.pets.filter(pet => pet.tutor.id === tutorId) || [];
        form.elements.petId.innerHTML = tutorPets.length ? tutorPets.map(pet => `<option value="${pet.id}">${escapeHtml(pet.nome)}</option>`).join('') : '<option value="">Nenhum pet vinculado</option>';
    });

    if (appointment) {
        document.getElementById('appointment-delete').style.display = 'inline-block';
        document.getElementById('appointment-delete').addEventListener('click', () => {
            if (!confirm('Deseja excluir esta consulta?')) return;
            calendar.save(calendar.appointments.filter(item => item.id !== appointmentId));
            closeModal();
            document.getElementById('appointment-delete').style.display = 'none';
            toast('Consulta excluída com sucesso.');
        });
    }
    document.getElementById('modal-backdrop').classList.add('open');
}

document.addEventListener('DOMContentLoaded', () => {
    if (document.getElementById('calendar-grid')) calendar.init();
});

async function loadTutorAccount() {
    try {
        const tutor = await api('/tutores/me');
        cache.tutores = [tutor];
        cache.pets = tutor.pets || [];
        const name = tutor.nome.split(' ')[0] + (tutor.nome.split(' ').length > 1 ? ' ' + tutor.nome.split(' ')[1] : '');
        name ? document.getElementById('user-name').textContent = name.replace(/\b\w/g, c => c.toUpperCase()) : '';
        name ? document.getElementById('avatar').textContent = name.charAt(0).toUpperCase() : '';
    } catch (_) {
        cache.tutores = [];
        cache.pets = [];
    }
}
