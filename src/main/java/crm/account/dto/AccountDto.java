package crm.account.dto;

public record AccountDto(
		String username,
		String name,
		String fio,
		String password,

		String birthday,
		String email,
		String telefon,
		String comment,

		int permissionId,
		String objectJson,
		String directionJson,
		String objectTypes,

		int disabled,
		int del,
		String color,

		long chiefId,
		int isChief,

		Long chatId,
		Long viewerId,
		int botAction,
		int botActionStep,
		int botCancel,
		String landlinePhone,
		int isPersonalVertical,
		Long officeId
) {
}