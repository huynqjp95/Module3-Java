drop database if exists exercise;
create database exercise;
use exercise;

create table students(
	id int auto_increment primary key,
    name varchar(100),
    age int
);

-- example data
INSERT INTO students (name, age) VALUES
('Nguyễn Văn An', 20),
('Trần Thị Bình', 21),
('Lê Hoàng Cường', 19),
('Phạm Minh Dũng', 22),
('Hoàng Thị Em', 20),
('Vũ Quang Huy', 23),
('Đặng Thu Hà', 21),
('Bùi Anh Khoa', 19),
('Ngô Thị Lan', 22),
('Đỗ Văn Minh', 20);

-- procedure 
delimiter //
create procedure add_student (in_name varchar(100), in_age int)
begin
	insert into students (name, age) values(in_name, in_age);
end //
delimiter ;

delimiter //
create procedure update_student (in_id int,in_name varchar(100), in_age int)
begin
    update students set name = in_name, age = in_age where id = in_id;
end //
delimiter ;

delimiter //
create procedure delete_students_by_age(in_age int)
begin
	-- set sql_safe_updates = 0;
	delete from students where age < in_age and id > 0;
    -- set sql_safe_updates = 1;
end //
delimiter ;