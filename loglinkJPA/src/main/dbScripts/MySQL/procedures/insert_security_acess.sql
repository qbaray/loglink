DELIMITER $$

DROP PROCEDURE IF EXISTS `insert_security_access`$$

CREATE DEFINER=`qbaray`@`%` PROCEDURE `insert_security_access`(
	IN secId 	VARCHAR(30),
	IN secName	VARCHAR(60),
	IN secDesc	VARCHAR(299),
	IN secParent	VARCHAR(30))
BEGIN
	INSERT INTO security_master(id, sec_name, sec_desc, sec_parent_id)
	VALUES (secId, secName, secDesc, secParent);
	
	COMMIT;
    END$$

DELIMITER ;