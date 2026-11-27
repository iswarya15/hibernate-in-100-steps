insert into course_details(id, fullname, created_date, last_updated_date) values(10001, 'JPA in 50 Steps', CURRENT_TIMESTAMP, current_timestamp);
insert into course_details(id, fullname, created_date, last_updated_date) values(10002, 'SpringBoot in 50 Steps', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
insert into course_details(id, fullname, created_date, last_updated_date) values(10003, 'Java in 50 Steps', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

insert into passport(id, number)
values(40001, 'A123');
insert into passport(id, number)
values(40002, 'B456');
insert into passport(id, number)
values(40003, 'C789');


insert into student(id, name, passport_id)
values(20001, 'Mer', 40001);
insert into student(id, name, passport_id)
values(20002, 'Yang', 40002);
insert into student(id, name, passport_id)
values(20003, 'Izzie', 40003);

insert into review(id, rating, description, course_id)
values(50001, '5','Great Course', 10001);
insert into review(id, rating, description,course_id)
values(50002, '4','Well documented', 10001);
insert into review(id, rating, description, course_id)
values(50003, '4','Good resource', 10002);

insert into student_course(student_id, course_id)
values(20001, 10001);
insert into student_course(student_id, course_id)
values(20001, 10002);
insert into student_course(student_id, course_id)
values(20001, 10003);
insert into student_course(student_id, course_id)
values(20002, 10001);
insert into student_course(student_id, course_id)
values(20003, 10001);
