DELIMITER $$

DROP PROCEDURE IF EXISTS `update_security_access`$$

CREATE DEFINER=`qbaray`@`%` PROCEDURE `update_security_access`(
	IN secId 	VARCHAR(30),
	IN secName	VARCHAR(60),
	IN secDesc	VARCHAR(299),
	IN secParent	VARCHAR(30))
BEGIN
	IF NOT secName IS NULL THEN
		UPDATE security_master
		SET sec_name = secName
		WHERE id = secId;
	END IF;
	
	IF NOT secDesc IS NULL THEN
		UPDATE security_master
		SET sec_desc = secDesc
		WHERE id = secId;
	END IF;
	
	IF NOT secParent IS NULL THEN
		UPDATE security_master
		SET sec_parent_id = secParent
		WHERE id = secId;
	END IF;
	
	COMMIT;
    END$$

DELIMITER ;