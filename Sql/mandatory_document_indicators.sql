create table if not exists mandatory_document_indicators(
doc_category_code varchar(255) not null,
doc_category_name varchar(255) null,
parameters varchar(255) null,
daily_updates varchar(255) null,
report_status varchar(255) null,
email_report varchar(255) null,
bypass_count varchar(255) null,
client_cert Integer null,
azure_conn varchar(255) null,
valid_data_sample varchar(255) null,
entity_state varchar(255) null,
constraint mandatory_document_indicators_pk primary key(doc_category_code));