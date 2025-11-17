create database FarmTOTable;


drop database FarmTOTable;

use FarmToTable;

create table if not exists Users (
user_id int primary key auto_increment,
username varchar(255),
password varchar(255),
email varchar(255) unique,
role enum('FARMER', 'RETAILER','CONSUMER') not null,
contact_info varchar(255),
created_at timestamp default current_timestamp,
updated_at timestamp default current_timestamp
); 

select * from Users;


drop table Users;


insert into users (username, password, email, role, contact_info) values('jabdulla', 'jabdulla', 'jabadull@l', 'FARMER', 2832300020);

select * from Users where username = 'rabdulla' and password = 'rabdulla';


-- FOREIGN KEY (DepartmentID) REFERENCES Departments(DepartmentID) ON DELETE CASCADE
insert into Produce (farmer_id, produce_name, price, quantity, delivery_options) values(1, 'apples', 1.50, 251, 'amazon'), 
(1, 'mangos', 2.50, 351, 'UPS');
delete from Produce where produce_id =1 and farmer_id =1;


create table if not exists Produce (
produce_id int primary key auto_increment,
farmer_id int,
produce_name varchar(255),
price double,
quantity long,
delivery_options varchar(255),
created_at timestamp default current_timestamp,
updated_at timestamp default current_timestamp,
constraint fk_produce_user foreign key (farmer_id) references Users(user_id) on delete cascade
);

-- add column mobile long after emailid;
drop table Produce;
alter table Produce add column farmer_id int, add constraint fk_Produce_user
foreign key (farmer_id) references Users(user_id) on delete cascade; 
select * from Produce;

update Produce set produce_name = 'apples' ,  price = 3.50 , quantity = 200  ,  delivery_options = 'amazon' where farmer_id = 1;  
-- foreign key  (retailer_id) references Users(user_id),
-- foreign key  (produce_id) references Produce(produce_id),


select * from Produce where farmer_id = 1 and produce_id=1;
delete from Produce where produce_id =1 and farmer_id =1;

create table if not exists Orders ( 
order_id int primary key auto_increment,
produce_id int,
retailer_id int,
quantity_ordered long,
total_price double,
status enum('PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED', 'CANCELLED') not null,
payment_status enum('PAID', 'UNPAID') not null,
created_at timestamp default current_timestamp, 
updated_at timestamp default current_timestamp,
constraint fk_orders_user foreign key (produce_id) references Produce(produce_id) on delete cascade,
constraint fk2_orders_user foreign key (retailer_id) references Users(user_id) on delete cascade
);
select * from Orders;
select order_id, retailer_id, status, quantity_ordered from  Orders;
select order_id, produce_id, status, quantity_ordered from  Orders;

drop table Orders;

select * from Orders where retailer_id =1;

alter table Orders add column retailer_id int, add constraint fk_Orders_user
foreign key (retailer_id) references Users(user_id); 

alter table Orders add column produce_id int, add constraint fk2_Orders_user
foreign key (produce_id) references Produce(produce_id) on delete cascade; 

alter table Orders modify column produce_id int, add constraint fk2_Orders_user
foreign key (produce_id) references Produce(produce_id) on delete cascade;

desc produce;

show create table orders;
alter table orders drop foreign key fk2_Orders_user;


create table if not exists Inventory ( inventory_id long primary key auto_increment,
foreign key  (produce_id) references Produce(produce_id) ON DELETE CASCADE,
stock_level long,
last_updated timestamp default current_timestamp
); 

create table if not exists Delivery( 
delivery_id int primary key auto_increment,
order_id int,
constraint fk2_orders_delivery foreign key (order_id) references Orders(order_id) on delete cascade,
delivery_status enum('IN_PROGRESS','OUT_FOR_DELIVERY','DELIVERED', 'FAILED'),
tracking_number varchar(255),
current_location varchar(255),
delivery_time_estimate timestamp default current_timestamp,
created_at timestamp default current_timestamp,
updated_at timestamp default current_timestamp
);


drop table Delivery;
select * from Delivery;
insert into Delivery (order_id, delivery_status, tracking_number, current_location) 
values(1, 'IN_PROGRESS', 'aaas2123324qw2', 'MD');

select * from Orders;
select order_id from Orders where retailer_id=2 AND produce_id=2 AND quantity_ordered=31 AND total_price=144.77 AND status='PENDING'AND payment_status='PAID'; 

select * from employees full join student on employees.sno = student.sno;
SELECT * FROM Orders FULL JOIN Delivery ON Delivery.order_id = Orders.order_id;

SELECT * FROM Orders LEFT JOIN Delivery ON orders.order_id = Delivery.order_id UNION SELECT * FROM Orders RIGHT JOIN Delivery ON Orders.order_id = Delivery.order_id;

create table if not exists Weather( weather_id long primary key auto_increment,
foreign key  (location_id) references Delivery(delivery_id) ON DELETE CASCADE,
temperature double,
humidity long,
weather_condition varchar(255),
forecast_time timestamp default current_timestamp
);
