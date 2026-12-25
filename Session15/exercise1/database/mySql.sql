drop database if exists exercise;
create database exercise;
use exercise;
create table products (
    product_id int auto_increment primary key ,
    product_name varchar(100) not null unique ,
    product_price float not null check ( product_price>0 ),
    product_title varchar(200) not null,
    product_created date not null,
    product_catalog varchar(100) not null,
    product_status bit default 1
);

insert into products (product_name, product_price, product_title, product_created, product_catalog)
values('iphone',1000,'sang chanh','2024-12-12','điện thoại');

-- procedure
    -- lấy tất cả thống tin sản phẩm
delimiter //
create procedure get_all_products()
begin
    select * from products;
end //
delimiter ;
    -- Kiểm tra sự tồn tại của danh mục
delimiter //
create procedure check_exist_catalog(in_catalog varchar(100),OUT result tinyint)
begin
    if exists(select 1 from products where product_catalog=in_catalog) then
        set result = 1;
    else
        set result = 0;
    end if;
end //
delimiter ;

    -- thêm mới 1 sản phẩm
delimiter //
create procedure add_product(in_product_name varchar(100),
                             in_product_price float,
                             in_product_title varchar(100),
                             in_product_created date,
                             in_product_catalog varchar(255))
begin
    insert into products(product_name, product_price,
                         product_title, product_created,
                         product_catalog)
        value (in_product_name,
               in_product_price,
               in_product_title,
              in_product_created,
              in_product_catalog);
end //
delimiter ;

    -- Cập nhật sản phẩm theo mã sản phẩm
delimiter //
create procedure update_product_by_id(in_id int,
                                      in_product_name varchar(100),
                                      in_product_price float,
                                      in_product_title varchar(100),
                                      in_product_created date,
                                      in_product_catalog varchar(255),
                                      in_status bit)
begin
    update products set product_name = in_product_name,
                        product_price = in_product_price,
                        product_title = in_product_title,
                        product_created = in_product_created,
                        product_catalog = in_product_catalog,
                        product_status = in_status
                    where product_id = in_id;
end //
delimiter ;

    --  Xóa một sản phẩm theo mã sản phẩm
delimiter //
create procedure delete_product_by_id(in_product_id int)
begin
    delete from products where product_id = in_product_id;
end //
delimiter ;

    -- Lấy thông tin sản phẩm theo mã sản phẩm
delimiter //
create procedure get_product_by_id(in_product_id int)
begin
    select * from products where product_id = in_product_id;
end //
delimiter ;

    -- Tìm kiếm sản phẩm theo tên sản phẩm (tương đối)
delimiter //
create procedure get_product_by_product_name(in_product_name varchar(100))
begin
    select * from products where product_name like concat('%',in_product_name,'%');
end //
delimiter ;

    -- Thống kê số lượng sản phẩm theo danh mục
delimiter //
create procedure count_products_by_catalog()
begin
    select product_catalog, count(*) as total
    from products
    group by product_catalog;
end //
delimiter ;

-- Sắp xếp sản phẩm theo giá tăng dần
delimiter //
create procedure sort_products_by_price()
begin
    select * from products order by product_price asc;
end //
delimiter ;