DELIMITER $$

DROP PROCEDURE IF EXISTS `kill_db_process`$$

CREATE DEFINER=`qbaray`@`%` PROCEDURE `kill_db_process`(IN dbname VARCHAR(30))
BEGIN
	DECLARE processId INT;
	DECLARE cur_done BOOLEAN DEFAULT FALSE;	
	
	DECLARE curProcess CURSOR FOR 
		SELECT id 
		FROM INFORMATION_SCHEMA.PROCESSLIST 
		WHERE db = dbname
		AND Info IS NULL;
		
	DECLARE CONTINUE HANDLER 
		FOR NOT FOUND SET cur_done = TRUE;	
		
	OPEN curProcess;
	
		cur_loop: LOOP
			FETCH curProcess INTO processId;
			
			IF cur_done THEN
				LEAVE cur_loop;
			END IF;	
			
			KILL processId;	
			
		END LOOP;	
	
	CLOSE curProcess;	
    END$$

DELIMITER ;