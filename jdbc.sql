create database weekend;
use weekend;

create table students(
	id int ,
     name varchar(50),
     email varchar(30)
);

insert into students(id, name, email) values(1 , "Anitha", "anitha123@gamil.com"),(2 , "Anith", "anith23@gamil.com");
desc students;

select * from students;