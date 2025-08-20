package my.projects.expense.exception;

import java.time.LocalDateTime;

public record ErrorDetails(LocalDateTime timeStamp,
							String message,
							String Details,
							String errorCode) {

}
