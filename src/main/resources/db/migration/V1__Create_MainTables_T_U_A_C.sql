create table users(
id int primary key AUTO_INCREMENT,
name varchar(50),
email varchar(50) unique,
password varchar(100)
);

create table course(
id int primary key AUTO_INCREMENT,
name varchar(100),
category varchar(50)
);

create table topics(
id int primary key AUTO_INCREMENT,
title varchar(100),
message varchar(1000),
creation_date date,
status tinyint,
id_user int,
id_course int,
FOREIGN KEY (id_user) REFERENCES users(id),
FOREIGN KEY (id_course) REFERENCES course(id)
);

create table answer(
id int primary key AUTO_INCREMENT,
message varchar(1000),
id_topic int,
creation_date datetime,
id_user int,
solution tinyint,
FOREIGN KEY (id_topic) REFERENCES topics(id),
FOREIGN KEY (id_user) REFERENCES users(id)
);