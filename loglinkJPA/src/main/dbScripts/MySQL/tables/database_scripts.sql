CREATE TABLE `ejb__timer__tbl` (
  `CREATIONTIMERAW` bigint(20) NOT NULL,
  `BLOB` blob,
  `TIMERID` varchar(255) NOT NULL,
  `CONTAINERID` bigint(20) NOT NULL,
  `OWNERID` varchar(255) DEFAULT NULL,
  `STATE` int(11) NOT NULL,
  `PKHASHCODE` int(11) NOT NULL,
  `INTERVALDURATION` bigint(20) NOT NULL,
  `INITIALEXPIRATIONRAW` bigint(20) NOT NULL,
  `LASTEXPIRATIONRAW` bigint(20) NOT NULL,
  `SCHEDULE` varchar(255) DEFAULT NULL,
  `APPLICATIONID` bigint(20) NOT NULL,
  PRIMARY KEY (`TIMERID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `users` (
  `id` varchar(30) NOT NULL,
  `username` varchar(60) NOT NULL,
  `userpass` varchar(60) DEFAULT NULL,
  `firstname` varchar(60) DEFAULT NULL,
  `lastname` varchar(60) DEFAULT NULL,
  `email` varchar(80) DEFAULT NULL,
  PRIMARY KEY (`id`,`username`),
  UNIQUE KEY `idx_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


CREATE TABLE `customers` (
  `id` varchar(30) NOT NULL,
  `customer` varchar(199) DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `customer_idx001` (`customer`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `log_types` (
  `id` varchar(30) NOT NULL,
  `log_type` varchar(30) NOT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `types_idx001` (`log_type`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


CREATE TABLE `modules` (
  `id` varchar(30) NOT NULL,
  `module` varchar(30) NOT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `module_idx01` (`module`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `logs` (
  `id` varchar(30) NOT NULL,
  `log_number` varchar(199) NOT NULL,
  `log_status` varchar(20) DEFAULT NULL,
  `log_datetime` datetime DEFAULT NULL,
  `log_description` text,
  `log_module` varchar(30) DEFAULT NULL,
  `log_type` varchar(30) DEFAULT NULL,
  `user_id` varchar(30) DEFAULT NULL,
  `customer_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `log_idx001` (`log_number`,`user_id`,`parent_log`),
  KEY `log_user` (`user_id`),
  CONSTRAINT `log_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE `logs` ADD COLUMN parent_log VARCHAR(30);

ALTER TABLE `logs` ADD COLUMN isdeleted VARCHAR(1) DEFAULT 'N';

CREATE TABLE `log_docs` (
  `id` varchar(30) NOT NULL,
  `filename` varchar(60) NOT NULL,
  `savedfilename` varchar(60) NOT NULL,
  `date_loaded` datetime NOT NULL,
  `is_img` varchar(3) NOT NULL,
  `log_id` varchar(30) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `filename` (`filename`,`log_id`),
  UNIQUE KEY `savedfilename` (`savedfilename`),
  KEY `doc_log` (`log_id`),
  CONSTRAINT `doc_log` FOREIGN KEY (`log_id`) REFERENCES `logs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `notes` (
  `id` varchar(30) NOT NULL,
  `note` text,
  `note_datetime` datetime DEFAULT NULL,
  `log_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `note_log` (`log_id`),
  CONSTRAINT `note_log` FOREIGN KEY (`log_id`) REFERENCES `logs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `objects` (
  `id` varchar(30) NOT NULL,
  `object_name` varchar(199) DEFAULT NULL,
  `log_id` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `object_log` (`log_id`),
  CONSTRAINT `object_log` FOREIGN KEY (`log_id`) REFERENCES `logs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `basic_check_out_conditions` (
  `id` VARCHAR(30) NOT NULL,
  `checkout_condition` VARCHAR(199) NOT NULL,
  `isdeleted` VARCHAR(1) DEFAULT 'N',
  `user_id` VARCHAR(30) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=INNODB DEFAULT CHARSET=latin1;

ALTER TABLE basic_check_out_conditions ADD COLUMN check_order INT;

CREATE TABLE `log_check_out_conditions` (
  `id` VARCHAR(30) NOT NULL,
  `log_id` VARCHAR(30) NOT NULL,
  `completed` VARCHAR(1) NOT NULL DEFAULT 'N',
  UNIQUE KEY `unique_cond_log` (`id`,`log_id`)
) ENGINE=INNODB DEFAULT CHARSET=latin1;

ALTER TABLE log_check_out_conditions ADD COLUMN check_order INT;

ALTER TABLE log_check_out_conditions ADD COLUMN checkout_condition VARCHAR(199);

ALTER TABLE objects ADD COLUMN notes VARCHAR(999);

ALTER TABLE users ADD COLUMN group_id VARCHAR(30);

ALTER TABLE users ADD COLUMN group_admin VARCHAR(1);

CREATE TABLE `groups` (
  `id` varchar(30) NOT NULL,
  `name` varchar(30) NOT NULL,
  `isdeleted` varchar(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


ALTER TABLE groups ADD COLUMN created_by VARCHAR(30);

ALTER TABLE `logs` ADD COLUMN assigned_by VARCHAR(30);

ALTER TABLE `logs` ADD COLUMN ref_number VARCHAR(30);

CREATE TABLE `work_log` (
  `id` varchar(30) NOT NULL,
  `log_id` varchar(30) NOT NULL,
  `start_time` datetime NOT NULL,
  `stop_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `KNK_LOG_ID` (`log_id`),
  CONSTRAINT `KNK_LOG_ID` FOREIGN KEY (`log_id`) REFERENCES `logs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE `logs`
ADD COLUMN working VARCHAR(1)
DEFAULT 'N';

ALTER TABLE `logs`
ADD COLUMN closed_datetime DATETIME;

ALTER TABLE notes
ADD COLUMN system_note VARCHAR(1)
DEFAULT 'N';

ALTER TABLE work_log
ADD COLUMN closed VARCHAR(1)
DEFAULT 'N';

CREATE TABLE `seq_id` (
  `id` varchar(30) NOT NULL,
  `char1` varchar(1) DEFAULT NULL,
  `char2` varchar(1) DEFAULT NULL,
  `num_part` bigint(11) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `audit_insert` (
  `id` VARCHAR(30) NOT NULL,
  `record_id` VARCHAR(30) NOT NULL,
  `inserted_by` VARCHAR(90) NOT NULL,
  `date_time` DATETIME NOT NULL,
  `table_name` VARCHAR(30) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `recd_unique` (`record_id`,`table_name`)
) ENGINE=INNODB DEFAULT CHARSET=latin1;

CREATE TABLE `audit_master` (
  `id` VARCHAR(30) NOT NULL,
  `table_name` VARCHAR(30) NOT NULL,
  `field_id` VARCHAR(30) NOT NULL,
  `field_name` VARCHAR(30) NOT NULL,
  `old_value` VARCHAR(299) DEFAULT NULL,
  `new_value` VARCHAR(299) DEFAULT NULL,
  `date_time` DATETIME NOT NULL,
  `modified_by` VARCHAR(30) NOT NULL,
  `trans_type` CHAR(1) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=INNODB DEFAULT CHARSET=latin1;

CREATE TABLE `app_settings` (
  `id` varchar(30) NOT NULL,
  `value` varchar(60) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO app_settings (id, VALUE) VALUES('LOGSDOCS','/home/mias/apps/loglink/uploads/logsdocs/');

commit;

alter table logs add column last_modified date;

update logs set last_modified = log_datetime;

commit;

ALTER TABLE notes MODIFY COLUMN note varchar(60);

ALTER TABLE `logs` MODIFY COLUMN log_description varchar(60);

INSERT INTO app_settings(id, VALUE)
VALUES('LOGSNOTES','/home/mias/apps/loglink/notes/');

commit;

ALTER TABLE work_log ADD COLUMN work_reason VARCHAR(199) DEFAULT NULL;

ALTER TABLE modules ADD COLUMN is_inactive VARCHAR(1) DEFAULT 'N';

ALTER TABLE log_types ADD COLUMN is_inactive VARCHAR(1) DEFAULT 'N';