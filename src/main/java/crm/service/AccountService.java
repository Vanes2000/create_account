package crm.service;

import crm.account.AccountData;
import crm.account.ObjectTypes;
import crm.account.dto.AccountDto;
import crm.account.AccountRole;
import crm.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import static crm.account.ObjectTypes.*;

@Service
@RequiredArgsConstructor
public class AccountService {

	private final AccountRepository accountRepository;

	private static final Logger log = Logger.getLogger(AccountService.class.getName());

	private String toJson(List<Integer> list) {
		return list.stream()
				.map(String::valueOf)
				.collect(Collectors.joining(",","[","]"));
	}

	private Long getOrCreateRootId( ) {

		Long rootId = accountRepository.getRoot(AccountData.ROOT_USERNAME);

		if (rootId == null) {
			log.info("Учётная запись root не найдена, выполняем создание");
			rootId = createRootAccount();
		} else {
			log.info("Учётная запись найдена " + rootId);
		}
		return rootId;
	}

	private Long getOrCreateDirectorRetail( ) {

		Long dirId = accountRepository.getRetailDirector(AccountData.RETAIL_DIRECTOR);

		if (dirId == null) {
			log.info("Учётная запись root не найдена, выполняем создание");
			dirId = getOrCreateDirectorRetail();
		} else {
			log.info("Учётная запись найдена " + dirId);
		}
		return dirId;
	}

	private long createRootAccount( ) {
		return createAccount(AccountData.ROOT_USERNAME,AccountRole.DBA,0,AccountData.ALL_OBJECT_TYPES,0);
	}

	@Transactional
	public void generateVerticalRetail( ) {
		long directorRetailId = createAccount("Retail_Dir_12",AccountRole.DIRECTOR_RETAIL,getOrCreateRootId(),AccountData.RETAIL_OBJECT_TYPES,0);

		//1 Ветка розницы: ЦУП -> его менеджеры
		long cupId_1 = createAccount("Retail_CUP_1",AccountRole.CUP_RETAIL,directorRetailId,AccountData.RETAIL_OBJECT_TYPES,0);
		createAccount("Retail_Manager_1.1",AccountRole.MANAGER_RETAIL, cupId_1, AccountData.PYATEROCHKA_MAGNIT_SLATA_OBJECT_TYPES,0);
		createAccount("Retail_Manager_1.2",AccountRole.MANAGER_RETAIL,cupId_1, AccountData.PYATEROCHKA_MAGNIT_OBJECT_TYPES,0);
		createAccount("Retail_Manager_1.3",AccountRole.MANAGER_RETAIL,cupId_1, AccountData.PYATEROCHKA_SLATA_OBJECT_TYPES,0);
		createAccount("Retail_Manager_1.4",AccountRole.MANAGER_RETAIL,cupId_1,Set.of(PYATEROCHKA, MAGNIT, SLATA),1);

		//2 Ветка розницы: ЦУП -> его менеджеры
		long cupId_2 = createAccount("Retail_CUP_2",AccountRole.CUP_RETAIL,directorRetailId,AccountData.RETAIL_OBJECT_TYPES,0);
		createAccount("Retail_Manager_2.1",AccountRole.MANAGER_RETAIL,cupId_2,AccountData.PYATEROCHKA_MAGNIT_SLATA_OBJECT_TYPES,0);
		createAccount("Retail_Manager_2.2",AccountRole.MANAGER_RETAIL,cupId_2, AccountData.PYATEROCHKA_MAGNIT_OBJECT_TYPES,0);
		createAccount("Retail_Manager_2.3",AccountRole.MANAGER_RETAIL,cupId_2, AccountData.PYATEROCHKA_SLATA_OBJECT_TYPES,0);
		createAccount("Retail_Manager_2.4",AccountRole.MANAGER_RETAIL,cupId_2,List.of(),1);

		//3 Ветка розницы: ЦУП -> его менеджеры
		long cupId_3 = createAccount("Retail_CUP_3",AccountRole.CUP_RETAIL,directorRetailId,AccountData.RETAIL_OBJECT_TYPES,0);
		createAccount("Retail_Manager_3.1",AccountRole.MANAGER_RETAIL,cupId_3,AccountData.PYATEROCHKA_MAGNIT_SLATA_OBJECT_TYPES,0);
		createAccount("Retail_Manager_3.2",AccountRole.MANAGER_RETAIL,cupId_3, AccountData.PYATEROCHKA_MAGNIT_OBJECT_TYPES,0);
		createAccount("Retail_Manager_3.3",AccountRole.MANAGER_RETAIL,cupId_3, AccountData.PYATEROCHKA_SLATA_OBJECT_TYPES,0);
		createAccount("Retail_Manager_3.4",AccountRole.MANAGER_RETAIL,cupId_3,List.of(1,2,3,4),1);

		//3 Ветка розницы: ЦУП -> его менеджеры - ветка полностью удалена
		long cupId_4 = createAccount("Retail_CUP_4",AccountRole.CUP_RETAIL,directorRetailId,AccountData.RETAIL_OBJECT_TYPES,1);
		createAccount("Retail_Manager_4.1",AccountRole.MANAGER_RETAIL,cupId_3,AccountData.PYATEROCHKA_MAGNIT_SLATA_OBJECT_TYPES,1);

	}

	@Transactional
	public void generateVerticalLogistics( ) {
		long directionLogisticsId = createAccount("Logistics_Dir",AccountRole.DIRECTOR_LOGISTICS,getOrCreateRootId(),AccountData.LOGISTICS_OBJECT_TYPES,0);

		//1 ветка логистики Рук.филл_1 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long rukFillLogisticsId_1 = createAccount("Ruk_Fill_Log_1",AccountRole.RUK_FILL_LOGISTICS,directionLogisticsId,AccountData.LOGISTICS_OBJECT_TYPES,0);
		long managerLogisticsId_1 = createAccount("Manager_Log_1.1",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_1,List.of(9,8),0);
		createAccount("Brig_Log_1.1",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_1,List.of(8),0);
		createAccount("Brig_Log_1.2",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_1,List.of(9),0);
		createAccount("Brig_Log_1.3",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_1,List.of(9,8),1);

		//1 ветка логистики Рук.филл_1 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2 = createAccount("Manager_Log_1.2",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_1,AccountData.LOGISTICS_OBJECT_TYPES,0);
		createAccount("Brig_Log_1.2.1",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2,List.of(8),0);
		createAccount("Brig_Log_1.2.2",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2,List.of(9),0);
		createAccount("Brig_Log_1.2.3",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2,List.of(9,8),1);

		//1 ветка логистики Рук.филл_1 -> менеджер
		createAccount("Manager_Log_1.3",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_1,List.of(11,12),0);
		createAccount("Manager_Log_1.4",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_1,AccountData.LOGISTICS_OBJECT_TYPES,1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long rukFillLogisticsId_2 = createAccount("Ruk_Fill_Log_2",AccountRole.RUK_FILL_LOGISTICS,directionLogisticsId,AccountData.LOGISTICS_OBJECT_TYPES,0);
		long managerLogisticsId_2_1 = createAccount("Manager_Log_2.1",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_2,List.of(9,8),0);
		createAccount("Brig_Log_2.1",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_1,List.of(8),0);
		createAccount("Brig_Log_2.2",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_1,List.of(9),0);
		createAccount("Brig_Log_2.3",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_1,List.of(9,8),1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2_2 = createAccount("Manager_Log_2.2",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_2,AccountData.LOGISTICS_OBJECT_TYPES,0);
		createAccount("Brig_Log_2.2.1",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_2,List.of(11,12),0);
		createAccount("Brig_Log_2.2.2",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_2,List.of(11),0);
		createAccount("Brig_Log_2.2.3",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_2,List.of(11,8),1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2_3 = createAccount("Manager_Log_2.3",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_2,List.of(11,12),0);
		createAccount("Brig_Log_2.3.1",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_3,List.of(11,12),0);
		createAccount("Brig_Log_2.3.2",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_3,List.of(11),0);
		createAccount("Brig_Log_2.3.3",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_3,List.of(11),1);

		//2 ветка логистики Рук.филл_2 -> менеджер -> бригадиры, которые находятся в подчинении у менеджера
		long managerLogisticsId_2_4 = createAccount("Manager_Log_2.4",AccountRole.MANAGER_LOGISTICS,rukFillLogisticsId_2,AccountData.LOGISTICS_OBJECT_TYPES,1);
		createAccount("Brig_Log_2.4.1",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_4,List.of(11,12),1);
		createAccount("Brig_Log_2.4.2",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_4,List.of(11),1);
		createAccount("Brig_Log_2.4.3",AccountRole.FOREMAN_LOGISTICS,managerLogisticsId_2_4,List.of(11),1);
	}

	@Transactional
	public void generateConstruction( ) {
		//Вертикаль Стройки
		long directionConstructionId = createAccount("Stroyki_Dir",AccountRole.DIRECTOR_CONSTRUCTION,getOrCreateRootId(),AccountData.CONSTRUCTION_OBJECT_TYPES,0);

		//1 ветка стройки Рук.филл_1 -> менеджеры, специалисты, МОСП -> прорабы которые находятся в подчинении у МОСП-а
		long rukFillConstructionId_1 = createAccount("Ruk_Fil_Stroi_1",AccountRole.RUK_FILL_CONSTRUCTION,directionConstructionId,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_1.1",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_1.2",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_1.3",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_1.4",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,1);

		//1 ветка стройки Рук.филл_1 -> специалисты
		createAccount("Spec_1.1",AccountRole.SPECIALIST_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Spec_1.2",AccountRole.SPECIALIST_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Spec_1.3",AccountRole.SPECIALIST_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,1);

		//1 ветка стройки Рук.филл_1 -> МОСП -> прорабы, которые находятся в подчинении у МОСП-а
		long mospId_1 = createAccount("Mosp_1",AccountRole.MOSP_CONSTRUCTION,rukFillConstructionId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Prorab_1.1",AccountRole.FOREMAN_CONSTRUCTION,mospId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Prorab_1.2",AccountRole.FOREMAN_CONSTRUCTION,mospId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Prorab_1.3",AccountRole.FOREMAN_CONSTRUCTION,mospId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Prorab_1.4",AccountRole.FOREMAN_CONSTRUCTION,mospId_1,AccountData.CONSTRUCTION_OBJECT_TYPES,1);

		//1 ветка стройки Рук.филл_1 -> МОСП -> прорабы, которые находятся в подчинении у МОСП-а - вся ветка удалённая
		long mospId_2 = createAccount("Mosp_2",AccountRole.MOSP_CONSTRUCTION,rukFillConstructionId_1,List.of(7),1);
		createAccount("Prorab_2.1",AccountRole.FOREMAN_CONSTRUCTION,mospId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,1);
		createAccount("Prorab_2.2",AccountRole.FOREMAN_CONSTRUCTION,mospId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,1);
		createAccount("Prorab_2.3",AccountRole.FOREMAN_CONSTRUCTION,mospId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,1);

		//2 ветка стройки Рук.филл_2 -> менеджеры
		long rukFillConstructionId_2 = createAccount("Ruk_Fil_Stroi_2",AccountRole.RUK_FILL_CONSTRUCTION,directionConstructionId,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_2.1",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_2.2",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_2.3",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Manager_Stroi_2.4",AccountRole.MANAGER_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,1);

		//2 ветка стройки Рук.филл_2 -> специалисты
		createAccount("Spec_2.1",AccountRole.SPECIALIST_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Spec_2.2",AccountRole.SPECIALIST_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,0);
		createAccount("Spec_2.3",AccountRole.SPECIALIST_CONSTRUCTION,rukFillConstructionId_2,AccountData.CONSTRUCTION_OBJECT_TYPES,1);
	}

	@Transactional
	public void generateAllStaff( ) {
		//Отдел контроля-качества
		long rokkId = createAccount("Rokk",AccountRole.ROKK,getOrCreateRootId(),AccountData.ALL_OBJECT_TYPES,0);
		createAccount("Okk",AccountRole.OKK,rokkId,AccountData.ALL_OBJECT_TYPES,0);

		//Оператор баз данных
		createAccount("Obd1",AccountRole.OBD,getOrCreateRootId(),AccountData.ALL_OBJECT_TYPES,0);

		//Бухгалтерия
		long rukBuxId = createAccount("Ruk_bux",AccountRole.HEAD_ACCOUNTANTS,getOrCreateRootId(),AccountData.ALL_OBJECT_TYPES,0);
		createAccount("bux_1",AccountRole.ACCOUNTANT,rukBuxId,AccountData.ALL_OBJECT_TYPES,0);
		createAccount("bux_2",AccountRole.ACCOUNTANT,rukBuxId,AccountData.ALL_OBJECT_TYPES,0);
		createAccount("bux_3",AccountRole.ACCOUNTANT,rukBuxId,AccountData.ALL_OBJECT_TYPES,0);

		//Миграционный учёт: РМУ СМУ
		long rmuId = createAccount("RMU1",AccountRole.RMU,getOrCreateRootId(),AccountData.ALL_OBJECT_TYPES,0);
		createAccount("SMU_1",AccountRole.SMU,rmuId,AccountData.ALL_OBJECT_TYPES,0);
		createAccount("SMU_2",AccountRole.SMU,rmuId,AccountData.ALL_OBJECT_TYPES,0);
		createAccount("SMU_3",AccountRole.SMU,rmuId,AccountData.ALL_OBJECT_TYPES,0);
		createAccount("SMU_4",AccountRole.SMU,rmuId,AccountData.ALL_OBJECT_TYPES,0);

		//Снабженец
		createAccount("snab",AccountRole.SNABZHENETS,getOrCreateRootId(),AccountData.ALL_OBJECT_TYPES,0);

		//Специалист ВР
		createAccount("Специалист ВР",AccountRole.SPESIALIST_VR,getOrCreateRootId(),AccountData.MAGNIT,0);

		//Аналитик данных
		createAccount("Аналитик",AccountRole.DATA_ANALYST,getOrCreateRootId(),List.of(1,2,3,8,9,11,12),0);

		//ДМ
		createAccount("dm_1",AccountRole.DM,getOrCreateDirectorRetail(),AccountData.MAGNIT,0);
		createAccount("dm_2",AccountRole.DM,getOrCreateDirectorRetail(),AccountData.MAGNIT,0);
		createAccount("dm_3",AccountRole.DM,getOrCreateDirectorRetail(),AccountData.MAGNIT,0);
		createAccount("dm_4",AccountRole.DM,getOrCreateDirectorRetail(),AccountData.MAGNIT,0);

	}

	@Transactional
	public void generateDm( ) {
		long directorId = getOrCreateDirectorRetail();
		for (int i = 1; i <= 4; i++) {
			createAccount("dm_" + i,AccountRole.DM,directorId,List.of(2),0);
		}
	}


	private long createAccount(String username,AccountRole type,long chiefId,
							   Set<ObjectTypes> objectTypes, int del) {
		AccountDto accountDto = new AccountDto(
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
				List<Integer> objectTypes =  ,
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
		long id = accountRepository.insertAccount(accountDto);
		accountRepository.insertTypes(id,objectTypes);
		accountRepository.insertDirections(id,type.getDirection());
		return id;
	}

}