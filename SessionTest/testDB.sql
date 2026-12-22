drop database if exists db_hotel_management;
create database db_hotel_management;
use db_hotel_management;

-- tạo bản 
create table room_bookings (
	booking_id int auto_increment primary key,
    customer_name varchar(100) not null,
    room_type varchar(100) not null,
    check_in_date datetime not null,
    check_out_date datetime not null,
    total_price decimal(10,2) not null,
    status varchar(30) not null
);

-- procedure create

-- lay tat ca room_bookings
delimiter //
create procedure get_all_bookings()
begin
	select * from room_bookings;
end //
delimiter ;

call get_all_bookings();

-- them mot phieu dat phong
delimiter //
create procedure insert_booking
	(p_customer_name varchar(100),
     p_room_type varchar(100),
     p_check_in_date datetime,
     p_check_out_date datetime,
     p_total_price decimal(10,2),
     p_status varchar(30)
     )
begin
	insert into room_bookings (customer_name,room_type,check_in_date,check_out_date,total_price,status)
    values(p_customer_name,p_room_type,p_check_in_date,p_check_out_date,p_total_price,p_status);
end //
delimiter ;

call insert_booking('Anh','Standard','2026-11-11 10:00:00','2026-12-12 10:00:00',1000,'Pending');

-- lay danh sach theo loai phong room_type
delimiter //
create procedure get_bookings_by_type()

