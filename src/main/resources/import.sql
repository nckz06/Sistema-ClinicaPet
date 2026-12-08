insert into tutor (nome, cpf, email, telefone, password, endereco) values ('Nicolas Silva Nogueira', '29419558878', 'nsn.nicolas@gmail.com', '12983087644', 'nckz06', 'Rua Um');
insert into tutor (nome, cpf, email, telefone, password, endereco) values ('Mateus Vieira Sabino Souza', '83305799803', 'mateusvieirasabino044@gmail.com', '12996993763', 'MateusVSZ', 'Rua Dois');
insert into tutor (nome, cpf, email, telefone, password, endereco) values ('Jennifer Mariah Silveira', '17316385820', 'jennifer_silveira@email.com', '12998123538', 'kGhSYblUhh', 'Rua Maria Isabel da Silva');

insert into pet (nome, especie, raca, sexo, status_reprodutivo, peso, tutor_id) values ('Maggy', 'cachorro', 'pitbull', 'FEMEA', 'ATIVO', 0, 1);
insert into pet (nome, especie, raca, sexo, status_reprodutivo, peso, tutor_id) values ('Max', 'cachorro', 'shiatsu', 'MACHO', 'ATIVO', 0, 2);
insert into pet (nome, especie, raca, sexo, status_reprodutivo, peso, tutor_id) values ('Mika', 'pássaro', 'calopsita', 'FEMEA', 'ATIVO', 0, 1);

INSERT INTO Funcionario(nome, email, cpf, password, cargo, telefone, tipo_acesso, unidade, crmv) VALUES ('Renato Anderson de Paula', 'renatoandersondepaula@cheryamur.com.br', '86359846845', 'HFmdk1zD5R', 'veterinario', '12988173298', 'ROLE_ADMIN', 'Rio de Janeiro', '529401');
INSERT INTO Funcionario(nome, email, cpf, password, cargo, telefone, tipo_acesso, unidade, crmv) VALUES ('Rebeca Agatha Jesus','rebeca_jesus@atento.com.br', '00978397878' ,'Fbkaj6kjbfa', 'veterinario', '12997993753', 'ROLE_RECEPCAO', 'São José dos Campos', '184920');
INSERT INTO Funcionario(nome, email, cpf, password, cargo, telefone, tipo_acesso, unidade, crmv) VALUES ('Alana Emanuelly Silvana da Luz', 'alana-daluz97@iquattro.com.br','31285077830', 'Fbkaj6kjbfa', 'veterinario', '12981407536', 'ROLE_PROFISSIONAL', 'São José dos Campos', '39104');


INSERT INTO users (email, password, roles) VALUES ('admin@clinicapet.com', '$2a$10$4QbXyCbmf8z00ISwFoDZE.Hrx5wDmJRinPgv4E9ELJCb5vHtGu5Wa', 'ROLE_ADMIN');
INSERT INTO users (email, password, roles) VALUES ('nsn.nicolas@gmail.com', '$2a$10$4QbXyCbmf8z00ISwFoDZE.Hrx5wDmJRinPgv4E9ELJCb5vHtGu5Wa', 'ROLE_USER');
INSERT INTO users (email, password, roles) VALUES ('prof@clinicapet.com', '$2a$10$4QbXyCbmf8z00ISwFoDZE.Hrx5wDmJRinPgv4E9ELJCb5vHtGu5Wa', 'ROLE_PROFISSIONAL');
INSERT INTO users (email, password, roles) VALUES ('recep@clinicapet.com', '$2a$10$4QbXyCbmf8z00ISwFoDZE.Hrx5wDmJRinPgv4E9ELJCb5vHtGu5Wa', 'ROLE_RECEPCAO');