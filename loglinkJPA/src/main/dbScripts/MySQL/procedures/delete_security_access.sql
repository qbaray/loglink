DELIMITER $$

DROP PROCEDURE IF EXISTS `delete_security_access`$$

CREATE DEFINER=`qbaray`@`%` PROCEDURE `delete_security_access`(
	IN secId 	VARCHAR(30))
BEGIN
	DELETE FROM security_master WHERE id = secId;
	
	COMMIT;
    END$$

DELIMITER ;