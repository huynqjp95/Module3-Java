drop database if exists exercise;
create database exercise;
use exercise;

create table accounts (
	id int auto_increment primary key,
    balance decimal(10,2)
);

insert into accounts (balance) values(1000),(500);

delimiter //
create procedure transfer_funds( transfer_id int,recept_id int , in_balance decimal(10,2),OUT out_message varchar(255))
begin
	declare v_balance decimal(10,2);
    select balance into v_balance from accounts where id = transfer_id;
    
    if in_balance is null or in_balance <=0 then
    set out_message = 'Số tiền phải lớn hơn không';
    elseif not exists (select 1 from accounts where id = transfer_id) then
    set out_message = 'Người gửi không tồn tại';
    elseif not exists (select 1 from accounts where id = recept_id) then
    set out_message = 'Người nhận không tồn tại';
    elseif transfer_id = recept_id then
    set out_message = 'Người nhận phải khác người gửi';
    elseif v_balance is null or v_balance < in_balance then
    set out_message = 'Không đủ tiền trong tài khoản';
    else 
		update accounts set balance = balance - in_balance where id = transfer_id;
        update accounts set balance = balance + in_balance where id = recept_id;
        set out_message = 'Chuyển tiền thành công';
	end if;
end //
delimiter ;