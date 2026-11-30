package crm.service;

import crm.account.Account;
import crm.account.AccountType;
import crm.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

	private final AccountRepository accountRepository;

	private String toJson(List<Integer> list) {
		return list.stream()
				.map(String::valueOf)
				.collect(Collectors.joining(",","[","]"));
	}

	@Transactional
	public void generate( ) {
		//Учётка ДБА
		long dbaId = createAccount("roots",AccountType.DBA,0,List.of(1,2,3,4,5,6,7,8,9,10,11,12,13),0);

//		//Вертикаль Розницы
		long directorRetailId = createAccount("Retail_Dir",AccountType.DIRECTOR_RETAIL,dbaId,List.of(1,2,3,4,5,6,12),0);

		//1 Ветка розницы: ЦУП -> его менеджеры
		long cupId_1 = createAccount("Retail_CUP_1",AccountType.CUP_RETAIL,directorRetailId,List.of(1,2,3,4,5,6,12),0);
		createAccount("Retail_Manager_1.1",AccountType.MANAGER_RETAIL,cupId_1,List.of(1,2,3),0);
		createAccount("Retail_Manager_1.2",AccountType.MANAGER_RETAIL,cupId_1,List.of(1,2),0);
		createAccount("Retail_Manager_1.3",AccountType.MANAGER_RETAIL,cupId_1,List.of(1,3),0);
		createAccount("Retail_Manager_1.4",AccountType.MANAGER_RETAIL,cupId_1,List.of(1,2,3,4),1);

		//2 Ветка розницы: ЦУП -> его менеджеры
		long cupId_2 = createAccount("Retail_CUP_2", AccountType.CUP_RETAIL,directorRetailId, List.of(1,2,3,4,5,6,12), 0);
		createAccount("Retail_Manager_2.1",AccountType.MANAGER_RETAIL,cupId_2,List.of(1,2,3),0);
		createAccount("Retail_Manager_2.2",AccountType.MANAGER_RETAIL,cupId_2,List.of(1,2),0);
		createAccount("Retail_Manager_2.3",AccountType.MANAGER_RETAIL,cupId_2,List.of(1,3),0);
		createAccount("Retail_Manager_2.4",AccountType.MANAGER_RETAIL,cupId_2,List.of(1,2,3,4),1);

		//3 Ветка розницы: ЦУП -> его менеджеры
		long cupId_3 = createAccount("Retail_CUP_3", AccountType.CUP_RETAIL,directorRetailId, List.of(1,2,3,4,5,6,7,12), 0);
		createAccount("Retail_Manager_3.1",AccountType.MANAGER_RETAIL,cupId_3,List.of(1,2,3),0);
		createAccount("Retail_Manager_3.2",AccountType.MANAGER_RETAIL,cupId_3,List.of(1,2),0);
		createAccount("Retail_Manager_3.3",AccountType.MANAGER_RETAIL,cupId_3,List.of(1,3),0);
		createAccount("Retail_Manager_3.4",AccountType.MANAGER_RETAIL,cupId_3,List.of(1,2,3,4),1);

		//3 Ветка розницы: ЦУП -> его менеджеры - ветка полностью удалена
		long cupId_4 = createAccount("Retail_CUP_4", AccountType.CUP_RETAIL,directorRetailId, List.of(1,2,3,4,5,6,7,12), 1);
		createAccount("Retail_Manager_4.1",AccountType.MANAGER_RETAIL,cupId_3,List.of(1,2,3),1);
		createAccount("Retail_Manager_4.2",AccountType.MANAGER_RETAIL,cupId_3,List.of(1,2),1);

//		//Вертикаль логистики
		long directionLogisticsId = createAccount("Logistics_Dir", AccountType.DIRECTOR_LOGISTICS, dbaId, List.of(8,9,10,11,12), 0);
//
//		//1 ветка логистики Рук.филл_1 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long rukFillLogisticsId_1 = createAccount("Ruk_Fill_Log_1", AccountType.RUK_FILL_LOGISTICS, directionLogisticsId, List.of(9,8,10,11,12), 0);
		long managerLogisticsId_1 = createAccount("Manager_Log_1.1", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_1, List.of(9,8), 0);
		createAccount("Brig_Log_1.1", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_1, List.of(8), 0);
		createAccount("Brig_Log_1.2", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_1, List.of(9), 0);
		createAccount("Brig_Log_1.3", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_1, List.of(9,8), 1);

		//1 ветка логистики Рук.филл_1 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2 = createAccount("Manager_Log_1.2", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_1, List.of(9,8,10,11,12), 0);
		createAccount("Brig_Log_1.2.1", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2, List.of(8), 0);
		createAccount("Brig_Log_1.2.2", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2, List.of(9), 0);
		createAccount("Brig_Log_1.2.3", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2, List.of(9,8), 1);

		//1 ветка логистики Рук.филл_1 -> менеджер
		createAccount("Manager_Log_1.3", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_1, List.of(11,12), 0);
		createAccount("Manager_Log_1.4", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_1, List.of(9,8,10,11,12), 1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long rukFillLogisticsId_2 = createAccount("Ruk_Fill_Log_2", AccountType.RUK_FILL_LOGISTICS, directionLogisticsId, List.of(9,8,10,11,12), 0);
		long managerLogisticsId_2_1 = createAccount("Manager_Log_2.1", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_2, List.of(9,8), 0);
		createAccount("Brig_Log_2.1", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_1, List.of(8), 0);
		createAccount("Brig_Log_2.2", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_1, List.of(9), 0);
		createAccount("Brig_Log_2.3", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_1, List.of(9,8), 1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2_2 = createAccount("Manager_Log_2.2", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_2, List.of(9,8,10,11,12), 0);
		createAccount("Brig_Log_2.2.1", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_2, List.of(11,12), 0);
		createAccount("Brig_Log_2.2.2", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_2, List.of(11), 0);
		createAccount("Brig_Log_2.2.3", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_2, List.of(11,8), 1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2_3 = createAccount("Manager_Log_2.3", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_2, List.of(11,12), 0);
		createAccount("Brig_Log_2.3.1", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_3, List.of(11,12), 0);
		createAccount("Brig_Log_2.3.2", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_3, List.of(11), 0);
		createAccount("Brig_Log_2.3.3", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_3, List.of(11), 1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2_4 = createAccount("Manager_Log_2.4", AccountType.MANAGER_LOGISTICS, rukFillLogisticsId_2, List.of(9,8,10,11,12), 1);
		createAccount("Brig_Log_2.4.1", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_4, List.of(11,12), 1);
		createAccount("Brig_Log_2.4.2", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_4, List.of(11), 1);
		createAccount("Brig_Log_2.4.3", AccountType.FOREMAN_LOGISTICS, managerLogisticsId_2_4, List.of(11), 1);


		//Вертикаль Стройки
		long directionConstructionId = createAccount("Stroyki_Dir", AccountType.DIRECTOR_CONSTRUCTION, dbaId, List.of(13), 0);

		//1 ветка стройки Рук.филл_1 -> менеджеры, специалисты, МОСП -> прорабы которые находятся в подчинении у МОСП-а
		long rukFillConstructionId_1 = createAccount("Ruk_Fil_Stroi_1", AccountType.RUK_FILL_CONSTRUCTION, directionConstructionId, List.of(13), 0);
		createAccount("Manager_Stroi_1.1", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 0);
		createAccount("Manager_Stroi_1.2", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 0);
		createAccount("Manager_Stroi_1.3", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 0);
		createAccount("Manager_Stroi_1.4", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 1);

		//1 ветка стройки Рук.филл_1 -> специалисты
		createAccount("Spec_1.1", AccountType.SPECIALIST_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 0);
		createAccount("Spec_1.2", AccountType.SPECIALIST_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 0);
		createAccount("Spec_1.3", AccountType.SPECIALIST_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 1);

		//1 ветка стройки Рук.филл_1 -> МОСП -> прорабы, которые находятся в подчинении у МОСП-а
		long mospId_1 = createAccount("Mosp_1", AccountType.MOSP_CONSTRUCTION, rukFillConstructionId_1, List.of(13), 0);
		createAccount("Prorab_1.1", AccountType.FOREMAN_CONSTRUCTION, mospId_1, List.of(13), 0 );
		createAccount("Prorab_1.2", AccountType.FOREMAN_CONSTRUCTION, mospId_1, List.of(13), 0 );
		createAccount("Prorab_1.3", AccountType.FOREMAN_CONSTRUCTION, mospId_1, List.of(13), 0 );
		createAccount("Prorab_1.4", AccountType.FOREMAN_CONSTRUCTION, mospId_1, List.of(13), 1 );

		//1 ветка стройки Рук.филл_1 -> МОСП -> прорабы, которые находятся в подчинении у МОСП-а - вся ветка удалённая
		long mospId_2 = createAccount("Mosp_2", AccountType.MOSP_CONSTRUCTION, rukFillConstructionId_1, List.of(7), 1);
		createAccount("Prorab_2.1", AccountType.FOREMAN_CONSTRUCTION, mospId_2, List.of(13), 1 );
		createAccount("Prorab_2.2", AccountType.FOREMAN_CONSTRUCTION, mospId_2, List.of(13), 1 );
		createAccount("Prorab_2.3", AccountType.FOREMAN_CONSTRUCTION, mospId_2, List.of(13), 1 );

		//2 ветка стройки Рук.филл_2 -> менеджеры
		long rukFillConstructionId_2 = createAccount("Ruk_Fil_Stroi_2", AccountType.RUK_FILL_CONSTRUCTION, directionConstructionId, List.of(7), 0);
		createAccount("Manager_Stroi_2.1", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 0);
		createAccount("Manager_Stroi_2.2", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 0);
		createAccount("Manager_Stroi_2.3", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 0);
		createAccount("Manager_Stroi_2.4", AccountType.MANAGER_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 1);

		//2 ветка стройки Рук.филл_2 -> специалисты
		createAccount("Spec_2.1", AccountType.SPECIALIST_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 0);
		createAccount("Spec_2.2", AccountType.SPECIALIST_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 0);
		createAccount("Spec_2.3", AccountType.SPECIALIST_CONSTRUCTION, rukFillConstructionId_2, List.of(13), 1);

		//Отдел контроля-качества
		long rokkId = createAccount("Rokk", AccountType.ROKK, dbaId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("Okk", AccountType.ОКК, rokkId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);

		//Оператор баз данных
		createAccount("Obd1", AccountType.OBD, dbaId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);

		//Бухгалтерия
		long rukBuxId = createAccount("Ruk_bux", AccountType.HEAD_ACCOUNTANTS, dbaId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("bux_1", AccountType.ACCOUNTANT, rukBuxId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("bux_2", AccountType.ACCOUNTANT, rukBuxId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("bux_3", AccountType.ACCOUNTANT, rukBuxId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);

		//Миграционный учёт: РМУ СМУ
		long rmuId = createAccount("RMU1", AccountType.RMU, dbaId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("SMU_1", AccountType.SMU, rmuId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("SMU_2", AccountType.SMU, rmuId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("SMU_3", AccountType.SMU, rmuId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);
		createAccount("SMU_4", AccountType.SMU, rmuId, List.of(1,2,3,4,5,6,7,8,9,10,11,12,13), 0);

	}

	private long createAccount(String username,AccountType type,long chiefId,
							   List<Integer> objectTypes,int del) {
		Account account = new Account(
				username,
				username,
				username,
				username,
				"1995-11-20",
				"test@test.ru",
				"+7(922)-548-25-29",
				null,
				type.getPermissionId(),
				"[]",
				toJson(type.getDirection()),
				toJson(objectTypes),
				0,
				del,
				"#000000",
				chiefId,
				type.getIsChief(),
				null,
				null,
				0,
				0,
				0,
				null,
				1,
				null
		);
		long id = accountRepository.insertAccount(account);
		accountRepository.insertTypes(id,objectTypes);
		accountRepository.insertDirections(id,type.getDirection());
		return id;
	}

}