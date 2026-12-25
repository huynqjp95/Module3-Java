drop database if exists db_hotel_management;
create database db_hotel_management;
use db_hotel_management;

-- tạo bản 
create table room_bookings (
	booking_id int auto_increment primary key,
    customer_name varchar(100) not null,
    room_type varchar(100) not null check ( room_type in('Standard','Deluxe','Suite') ),
    check_in_date datetime not null,
    check_out_date datetime not null,
    total_price decimal(10,2) not null,
    status varchar(30) not null check ( status in ('Pending','CheckedIn','CheckedOut','Cancelled') )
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
    values(p_customer_name,
           p_room_type,
           p_check_in_date,
           p_check_out_date,
           p_total_price,
           p_status);
end //
delimiter ;

call insert_booking('Anh',
                    'Standard',
                    '2026-11-11 10:00:00',
                    '2026-12-12 10:00:00',
                    1000,
                    'Pending');

-- lay danh sach theo loai phong room_type
delimiter //
create procedure get_bookings_by_room_type(p_room_type varchar(100))
begin
    select * from room_bookings where room_type = p_room_type;
end //
delimiter ;

-- Procedure cập nhật thông tin phiếu đặt phòng theo booking_id
delimiter //
create procedure update_by_id(p_id int,
                              p_customer_name varchar(100),
                              p_room_type varchar(100),
                              p_check_in_date datetime,
                              p_check_out_date datetime,
                              p_total_price decimal(10,2),
                              p_status varchar(30))
begin
    update room_bookings set customer_name = p_customer_name,
                             room_type = p_room_type,
                             check_in_date = p_check_in_date,
                             check_out_date = p_check_out_date,
                             total_price = p_total_price,
                             status = p_status
    where booking_id = p_id;
end //
delimiter ;

-- Procedure xóa phiếu đặt phòng theo booking_id
delimiter //
create procedure delete_by_id (p_id int)
begin
    delete from room_bookings where booking_id = p_id;
end //
delimiter ;

-- Procedure tìm phiếu đặt phòng theo tên khách hàng customer_name (gần đúng, ko phân biệt hoa thường)
delimiter //
create procedure search_by_customer_name(p_customer_name varchar(100))
begin
    select * from room_bookings where customer_name like concat('%',p_customer_name,'%');
end //
