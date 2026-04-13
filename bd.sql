create database ERP;
use ERP;
create table produtos(
id int not null auto_increment primary key,
nome varchar(100) not null,
quantidade int not null,
precoVenda double not null,
precoCompra double not null,
categoria varchar(100) not null
);