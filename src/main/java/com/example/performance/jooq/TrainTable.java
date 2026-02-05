package com.example.performance.jooq;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.impl.DSL;
import org.jooq.impl.SQLDataType;

public final class TrainTable {
	public static final Table<?> TRAIN = DSL.table(DSL.name("train"));

	public static final Field<String> ID = DSL.field(DSL.name("Id"), SQLDataType.VARCHAR);
	public static final Field<Long> MS_SUB_CLASS = DSL.field(DSL.name("MSSubClass"), SQLDataType.BIGINT);
	public static final Field<String> MS_ZONING = DSL.field(DSL.name("MSZoning"), SQLDataType.VARCHAR);
	public static final Field<Double> LOT_FRONTAGE = DSL.field(DSL.name("LotFrontage"), SQLDataType.DOUBLE);
	public static final Field<Long> LOT_AREA = DSL.field(DSL.name("LotArea"), SQLDataType.BIGINT);
	public static final Field<String> STREET = DSL.field(DSL.name("Street"), SQLDataType.VARCHAR);
	public static final Field<String> ALLEY = DSL.field(DSL.name("Alley"), SQLDataType.VARCHAR);
	public static final Field<String> LOT_SHAPE = DSL.field(DSL.name("LotShape"), SQLDataType.VARCHAR);
	public static final Field<String> LAND_CONTOUR = DSL.field(DSL.name("LandContour"), SQLDataType.VARCHAR);
	public static final Field<String> UTILITIES = DSL.field(DSL.name("Utilities"), SQLDataType.VARCHAR);
	public static final Field<String> LOT_CONFIG = DSL.field(DSL.name("LotConfig"), SQLDataType.VARCHAR);
	public static final Field<String> LAND_SLOPE = DSL.field(DSL.name("LandSlope"), SQLDataType.VARCHAR);
	public static final Field<String> NEIGHBORHOOD = DSL.field(DSL.name("Neighborhood"), SQLDataType.VARCHAR);
	public static final Field<String> CONDITION1 = DSL.field(DSL.name("Condition1"), SQLDataType.VARCHAR);
	public static final Field<String> CONDITION2 = DSL.field(DSL.name("Condition2"), SQLDataType.VARCHAR);
	public static final Field<String> BLDG_TYPE = DSL.field(DSL.name("BldgType"), SQLDataType.VARCHAR);
	public static final Field<String> HOUSE_STYLE = DSL.field(DSL.name("HouseStyle"), SQLDataType.VARCHAR);
	public static final Field<Long> OVERALL_QUAL = DSL.field(DSL.name("OverallQual"), SQLDataType.BIGINT);
	public static final Field<Long> OVERALL_COND = DSL.field(DSL.name("OverallCond"), SQLDataType.BIGINT);
	public static final Field<Long> YEAR_BUILT = DSL.field(DSL.name("YearBuilt"), SQLDataType.BIGINT);
	public static final Field<Long> YEAR_REMOD_ADD = DSL.field(DSL.name("YearRemodAdd"), SQLDataType.BIGINT);
	public static final Field<String> ROOF_STYLE = DSL.field(DSL.name("RoofStyle"), SQLDataType.VARCHAR);
	public static final Field<String> ROOF_MATL = DSL.field(DSL.name("RoofMatl"), SQLDataType.VARCHAR);
	public static final Field<String> EXTERIOR1ST = DSL.field(DSL.name("Exterior1st"), SQLDataType.VARCHAR);
	public static final Field<String> EXTERIOR2ND = DSL.field(DSL.name("Exterior2nd"), SQLDataType.VARCHAR);
	public static final Field<String> MAS_VNR_TYPE = DSL.field(DSL.name("MasVnrType"), SQLDataType.VARCHAR);
	public static final Field<Double> MAS_VNR_AREA = DSL.field(DSL.name("MasVnrArea"), SQLDataType.DOUBLE);
	public static final Field<String> EXTER_QUAL = DSL.field(DSL.name("ExterQual"), SQLDataType.VARCHAR);
	public static final Field<String> EXTER_COND = DSL.field(DSL.name("ExterCond"), SQLDataType.VARCHAR);
	public static final Field<String> FOUNDATION = DSL.field(DSL.name("Foundation"), SQLDataType.VARCHAR);
	public static final Field<String> BSMT_QUAL = DSL.field(DSL.name("BsmtQual"), SQLDataType.VARCHAR);
	public static final Field<String> BSMT_COND = DSL.field(DSL.name("BsmtCond"), SQLDataType.VARCHAR);
	public static final Field<String> BSMT_EXPOSURE = DSL.field(DSL.name("BsmtExposure"), SQLDataType.VARCHAR);
	public static final Field<String> BSMT_FIN_TYPE1 = DSL.field(DSL.name("BsmtFinType1"), SQLDataType.VARCHAR);
	public static final Field<Long> BSMT_FIN_SF1 = DSL.field(DSL.name("BsmtFinSF1"), SQLDataType.BIGINT);
	public static final Field<String> BSMT_FIN_TYPE2 = DSL.field(DSL.name("BsmtFinType2"), SQLDataType.VARCHAR);
	public static final Field<Long> BSMT_FIN_SF2 = DSL.field(DSL.name("BsmtFinSF2"), SQLDataType.BIGINT);
	public static final Field<Long> BSMT_UNF_SF = DSL.field(DSL.name("BsmtUnfSF"), SQLDataType.BIGINT);
	public static final Field<Long> TOTAL_BSMT_SF = DSL.field(DSL.name("TotalBsmtSF"), SQLDataType.BIGINT);
	public static final Field<String> HEATING = DSL.field(DSL.name("Heating"), SQLDataType.VARCHAR);
	public static final Field<String> HEATING_QC = DSL.field(DSL.name("HeatingQC"), SQLDataType.VARCHAR);
	public static final Field<String> CENTRAL_AIR = DSL.field(DSL.name("CentralAir"), SQLDataType.VARCHAR);
	public static final Field<String> ELECTRICAL = DSL.field(DSL.name("Electrical"), SQLDataType.VARCHAR);
	public static final Field<Long> FIRST_FLR_SF = DSL.field(DSL.name("1stFlrSF"), SQLDataType.BIGINT);
	public static final Field<Long> SECOND_FLR_SF = DSL.field(DSL.name("2ndFlrSF"), SQLDataType.BIGINT);
	public static final Field<Long> LOW_QUAL_FIN_SF = DSL.field(DSL.name("LowQualFinSF"), SQLDataType.BIGINT);
	public static final Field<Long> GR_LIV_AREA = DSL.field(DSL.name("GrLivArea"), SQLDataType.BIGINT);
	public static final Field<Long> BSMT_FULL_BATH = DSL.field(DSL.name("BsmtFullBath"), SQLDataType.BIGINT);
	public static final Field<Long> BSMT_HALF_BATH = DSL.field(DSL.name("BsmtHalfBath"), SQLDataType.BIGINT);
	public static final Field<Long> FULL_BATH = DSL.field(DSL.name("FullBath"), SQLDataType.BIGINT);
	public static final Field<Long> HALF_BATH = DSL.field(DSL.name("HalfBath"), SQLDataType.BIGINT);
	public static final Field<Long> BEDROOM_ABV_GR = DSL.field(DSL.name("BedroomAbvGr"), SQLDataType.BIGINT);
	public static final Field<Long> KITCHEN_ABV_GR = DSL.field(DSL.name("KitchenAbvGr"), SQLDataType.BIGINT);
	public static final Field<String> KITCHEN_QUAL = DSL.field(DSL.name("KitchenQual"), SQLDataType.VARCHAR);
	public static final Field<Long> TOT_RMS_ABV_GRD = DSL.field(DSL.name("TotRmsAbvGrd"), SQLDataType.BIGINT);
	public static final Field<String> FUNCTIONAL = DSL.field(DSL.name("Functional"), SQLDataType.VARCHAR);
	public static final Field<Long> FIREPLACES = DSL.field(DSL.name("Fireplaces"), SQLDataType.BIGINT);
	public static final Field<String> FIREPLACE_QU = DSL.field(DSL.name("FireplaceQu"), SQLDataType.VARCHAR);
	public static final Field<String> GARAGE_TYPE = DSL.field(DSL.name("GarageType"), SQLDataType.VARCHAR);
	public static final Field<Double> GARAGE_YR_BLT = DSL.field(DSL.name("GarageYrBlt"), SQLDataType.DOUBLE);
	public static final Field<String> GARAGE_FINISH = DSL.field(DSL.name("GarageFinish"), SQLDataType.VARCHAR);
	public static final Field<Long> GARAGE_CARS = DSL.field(DSL.name("GarageCars"), SQLDataType.BIGINT);
	public static final Field<Long> GARAGE_AREA = DSL.field(DSL.name("GarageArea"), SQLDataType.BIGINT);
	public static final Field<String> GARAGE_QUAL = DSL.field(DSL.name("GarageQual"), SQLDataType.VARCHAR);
	public static final Field<String> GARAGE_COND = DSL.field(DSL.name("GarageCond"), SQLDataType.VARCHAR);
	public static final Field<String> PAVED_DRIVE = DSL.field(DSL.name("PavedDrive"), SQLDataType.VARCHAR);
	public static final Field<Long> WOOD_DECK_SF = DSL.field(DSL.name("WoodDeckSF"), SQLDataType.BIGINT);
	public static final Field<Long> OPEN_PORCH_SF = DSL.field(DSL.name("OpenPorchSF"), SQLDataType.BIGINT);
	public static final Field<Long> ENCLOSED_PORCH = DSL.field(DSL.name("EnclosedPorch"), SQLDataType.BIGINT);
	public static final Field<Long> THREE_SSN_PORCH = DSL.field(DSL.name("3SsnPorch"), SQLDataType.BIGINT);
	public static final Field<Long> SCREEN_PORCH = DSL.field(DSL.name("ScreenPorch"), SQLDataType.BIGINT);
	public static final Field<Long> POOL_AREA = DSL.field(DSL.name("PoolArea"), SQLDataType.BIGINT);
	public static final Field<String> POOL_QC = DSL.field(DSL.name("PoolQC"), SQLDataType.VARCHAR);
	public static final Field<String> FENCE = DSL.field(DSL.name("Fence"), SQLDataType.VARCHAR);
	public static final Field<String> MISC_FEATURE = DSL.field(DSL.name("MiscFeature"), SQLDataType.VARCHAR);
	public static final Field<Long> MISC_VAL = DSL.field(DSL.name("MiscVal"), SQLDataType.BIGINT);
	public static final Field<Long> MO_SOLD = DSL.field(DSL.name("MoSold"), SQLDataType.BIGINT);
	public static final Field<Long> YR_SOLD = DSL.field(DSL.name("YrSold"), SQLDataType.BIGINT);
	public static final Field<String> SALE_TYPE = DSL.field(DSL.name("SaleType"), SQLDataType.VARCHAR);
	public static final Field<String> SALE_CONDITION = DSL.field(DSL.name("SaleCondition"), SQLDataType.VARCHAR);
	public static final Field<Long> SALE_PRICE = DSL.field(DSL.name("SalePrice"), SQLDataType.BIGINT);
	public static final List<Field<?>> ALL_FIELDS = List.of(
		ID,
		MS_SUB_CLASS,
		MS_ZONING,
		LOT_FRONTAGE,
		LOT_AREA,
		STREET,
		ALLEY,
		LOT_SHAPE,
		LAND_CONTOUR,
		UTILITIES,
		LOT_CONFIG,
		LAND_SLOPE,
		NEIGHBORHOOD,
		CONDITION1,
		CONDITION2,
		BLDG_TYPE,
		HOUSE_STYLE,
		OVERALL_QUAL,
		OVERALL_COND,
		YEAR_BUILT,
		YEAR_REMOD_ADD,
		ROOF_STYLE,
		ROOF_MATL,
		EXTERIOR1ST,
		EXTERIOR2ND,
		MAS_VNR_TYPE,
		MAS_VNR_AREA,
		EXTER_QUAL,
		EXTER_COND,
		FOUNDATION,
		BSMT_QUAL,
		BSMT_COND,
		BSMT_EXPOSURE,
		BSMT_FIN_TYPE1,
		BSMT_FIN_SF1,
		BSMT_FIN_TYPE2,
		BSMT_FIN_SF2,
		BSMT_UNF_SF,
		TOTAL_BSMT_SF,
		HEATING,
		HEATING_QC,
		CENTRAL_AIR,
		ELECTRICAL,
		FIRST_FLR_SF,
		SECOND_FLR_SF,
		LOW_QUAL_FIN_SF,
		GR_LIV_AREA,
		BSMT_FULL_BATH,
		BSMT_HALF_BATH,
		FULL_BATH,
		HALF_BATH,
		BEDROOM_ABV_GR,
		KITCHEN_ABV_GR,
		KITCHEN_QUAL,
		TOT_RMS_ABV_GRD,
		FUNCTIONAL,
		FIREPLACES,
		FIREPLACE_QU,
		GARAGE_TYPE,
		GARAGE_YR_BLT,
		GARAGE_FINISH,
		GARAGE_CARS,
		GARAGE_AREA,
		GARAGE_QUAL,
		GARAGE_COND,
		PAVED_DRIVE,
		WOOD_DECK_SF,
		OPEN_PORCH_SF,
		ENCLOSED_PORCH,
		THREE_SSN_PORCH,
		SCREEN_PORCH,
		POOL_AREA,
		POOL_QC,
		FENCE,
		MISC_FEATURE,
		MISC_VAL,
		MO_SOLD,
		YR_SOLD,
		SALE_TYPE,
		SALE_CONDITION,
		SALE_PRICE
	);

	private static final Map<String, Field<?>> FIELD_MAP;

	static {
		Map<String, Field<?>> fields = new HashMap<>();
		fields.put("Id", ID);
		fields.put("MSSubClass", MS_SUB_CLASS);
		fields.put("MSZoning", MS_ZONING);
		fields.put("LotFrontage", LOT_FRONTAGE);
		fields.put("LotArea", LOT_AREA);
		fields.put("Street", STREET);
		fields.put("Alley", ALLEY);
		fields.put("LotShape", LOT_SHAPE);
		fields.put("LandContour", LAND_CONTOUR);
		fields.put("Utilities", UTILITIES);
		fields.put("LotConfig", LOT_CONFIG);
		fields.put("LandSlope", LAND_SLOPE);
		fields.put("Neighborhood", NEIGHBORHOOD);
		fields.put("Condition1", CONDITION1);
		fields.put("Condition2", CONDITION2);
		fields.put("BldgType", BLDG_TYPE);
		fields.put("HouseStyle", HOUSE_STYLE);
		fields.put("OverallQual", OVERALL_QUAL);
		fields.put("OverallCond", OVERALL_COND);
		fields.put("YearBuilt", YEAR_BUILT);
		fields.put("YearRemodAdd", YEAR_REMOD_ADD);
		fields.put("RoofStyle", ROOF_STYLE);
		fields.put("RoofMatl", ROOF_MATL);
		fields.put("Exterior1st", EXTERIOR1ST);
		fields.put("Exterior2nd", EXTERIOR2ND);
		fields.put("MasVnrType", MAS_VNR_TYPE);
		fields.put("MasVnrArea", MAS_VNR_AREA);
		fields.put("ExterQual", EXTER_QUAL);
		fields.put("ExterCond", EXTER_COND);
		fields.put("Foundation", FOUNDATION);
		fields.put("BsmtQual", BSMT_QUAL);
		fields.put("BsmtCond", BSMT_COND);
		fields.put("BsmtExposure", BSMT_EXPOSURE);
		fields.put("BsmtFinType1", BSMT_FIN_TYPE1);
		fields.put("BsmtFinSF1", BSMT_FIN_SF1);
		fields.put("BsmtFinType2", BSMT_FIN_TYPE2);
		fields.put("BsmtFinSF2", BSMT_FIN_SF2);
		fields.put("BsmtUnfSF", BSMT_UNF_SF);
		fields.put("TotalBsmtSF", TOTAL_BSMT_SF);
		fields.put("Heating", HEATING);
		fields.put("HeatingQC", HEATING_QC);
		fields.put("CentralAir", CENTRAL_AIR);
		fields.put("Electrical", ELECTRICAL);
		fields.put("1stFlrSF", FIRST_FLR_SF);
		fields.put("2ndFlrSF", SECOND_FLR_SF);
		fields.put("LowQualFinSF", LOW_QUAL_FIN_SF);
		fields.put("GrLivArea", GR_LIV_AREA);
		fields.put("BsmtFullBath", BSMT_FULL_BATH);
		fields.put("BsmtHalfBath", BSMT_HALF_BATH);
		fields.put("FullBath", FULL_BATH);
		fields.put("HalfBath", HALF_BATH);
		fields.put("BedroomAbvGr", BEDROOM_ABV_GR);
		fields.put("KitchenAbvGr", KITCHEN_ABV_GR);
		fields.put("KitchenQual", KITCHEN_QUAL);
		fields.put("TotRmsAbvGrd", TOT_RMS_ABV_GRD);
		fields.put("Functional", FUNCTIONAL);
		fields.put("Fireplaces", FIREPLACES);
		fields.put("FireplaceQu", FIREPLACE_QU);
		fields.put("GarageType", GARAGE_TYPE);
		fields.put("GarageYrBlt", GARAGE_YR_BLT);
		fields.put("GarageFinish", GARAGE_FINISH);
		fields.put("GarageCars", GARAGE_CARS);
		fields.put("GarageArea", GARAGE_AREA);
		fields.put("GarageQual", GARAGE_QUAL);
		fields.put("GarageCond", GARAGE_COND);
		fields.put("PavedDrive", PAVED_DRIVE);
		fields.put("WoodDeckSF", WOOD_DECK_SF);
		fields.put("OpenPorchSF", OPEN_PORCH_SF);
		fields.put("EnclosedPorch", ENCLOSED_PORCH);
		fields.put("3SsnPorch", THREE_SSN_PORCH);
		fields.put("ScreenPorch", SCREEN_PORCH);
		fields.put("PoolArea", POOL_AREA);
		fields.put("PoolQC", POOL_QC);
		fields.put("Fence", FENCE);
		fields.put("MiscFeature", MISC_FEATURE);
		fields.put("MiscVal", MISC_VAL);
		fields.put("MoSold", MO_SOLD);
		fields.put("YrSold", YR_SOLD);
		fields.put("SaleType", SALE_TYPE);
		fields.put("SaleCondition", SALE_CONDITION);
		fields.put("SalePrice", SALE_PRICE);

		Map<String, Field<?>> normalized = new HashMap<>();
		for (Map.Entry<String, Field<?>> entry : fields.entrySet()) {
			normalized.put(entry.getKey(), entry.getValue());
			normalized.put(entry.getKey().toLowerCase(), entry.getValue());
		}
		FIELD_MAP = Collections.unmodifiableMap(normalized);
	}

	private TrainTable() {
	}

	public static Field<?> getField(String name) {
		if (name == null) {
			return null;
		}
		Field<?> field = FIELD_MAP.get(name);
		if (field != null) {
			return field;
		}
		return FIELD_MAP.get(name.toLowerCase());
	}
}
