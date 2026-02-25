DELIMITER $$

CREATE
    /*!50017 DEFINER = 'qbaray'@'%' */
    TRIGGER `tgr_check_out_conditions` AFTER INSERT ON `logs` 
    FOR EACH ROW 	
    BEGIN
	DECLARE refId VARCHAR(30);	
	
	SET refId = (SELECT usr.group_id	
		     FROM users usr
		     WHERE usr.id = NEW.user_id);
	
	IF (refId IS NULL) THEN
		SET refId = NEW.user_id;
	END IF;
	
	IF (NEW.parent_log IS NULL) THEN
		INSERT INTO log_check_out_conditions (id, log_id, check_order, checkout_condition) (SELECT basic_check_out_conditions.id, NEW.id, check_order, basic_check_out_conditions.checkout_condition 
								   FROM basic_check_out_conditions 
								   WHERE basic_check_out_conditions.isdeleted = 'N'
								   AND user_id = refId);
	END IF;						   
    END;
$$

DELIMITER ;