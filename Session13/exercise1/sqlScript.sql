drop database if exists exercise;
create database exercise;
use exercise;
create table students (
	student_id int auto_increment primary key,
    full_name varchar(100) not null,
    date_of_birth  date not null,
    email varchar(100) unique not null
);

-- data example 
INSERT INTO students (full_name, date_of_birth, email)
VALUES
('Nguyen Van An', '2000-05-12', 'an.nguyen@gmail.com'),
('Tran Thi Binh', '2001-08-23', 'binh.tran@gmail.com'),
('Le Van Cuong', '1999-11-05', 'cuong.le@gmail.com'),
('Pham Thi Dung', '2002-03-17', 'dung.pham@gmail.com'),
('Hoang Van Duc', '2000-07-29', 'duc.hoang@gmail.com'),
('Vu Thi Hoa', '2001-01-14', 'hoa.vu@gmail.com'),
('Dang Van Hung', '1998-12-08', 'hung.dang@gmail.com'),
('Bui Thi Lan', '2002-06-21', 'lan.bui@gmail.com'),
('Do Van Minh', '2000-09-30', 'minh.do@gmail.com'),
('Ngo Thi Nga', '2001-04-11', 'nga.ngo@gmail.com');

-- get_all_student procedure
delimiter //
create procedure get_all_student()
begin
	select * from students;
end //
delimiter ;

-- add_student procedure
delimiter //
create procedure add_student (in_full_name varchar(100),in_date_of_birth date, in_email varchar(100))
begin
	insert into students (full_name, date_of_birth, email) 
		values (in_full_name, in_date_of_birth, in_email);
end //
delimiter ;

-- update_student procedure
delimiter //
create procedure update_student (in_id int, in_full_name varchar(100),in_date_of_birth date, in_email varchar(100))
begin
	update students set full_name = in_full_name, date_of_birth = in_date_of_birth, email = in_email
		where student_id = in_id;
end //
delimiter ;

-- find_student_by_id procedure
delimiter //
create procedure find_student_by_id (in_id int)
begin
	select * from students where student_id = in_id;
end //
delimiter ;

-- find_student_by_name procedure
delimiter //
create procedure find_student_by_name (in_name varchar(100))
begin
	select * from students where full_name like concat('%',in_name,'%');
end //
delimiter ;

-- delete_student procedure
delimiter //
create procedure delete_student(in_id int)
begin
	delete from students where student_id = in_id;
end //
delimiter ;

