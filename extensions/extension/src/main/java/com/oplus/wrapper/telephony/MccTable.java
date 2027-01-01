package com.oplus.wrapper.telephony;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * Minimal ColorOS MccTable wrapper. Prefers the AOSP internal implementation when reachable by
 * reflection and falls back to the common MCC-to-ISO table below.
 */
public final class MccTable {
    private static final Map<Integer, String> FALLBACK = new HashMap<>();

    static {
        FALLBACK.put(202, "GR");
        FALLBACK.put(204, "NL");
        FALLBACK.put(206, "BE");
        FALLBACK.put(208, "FR");
        FALLBACK.put(212, "MC");
        FALLBACK.put(213, "AD");
        FALLBACK.put(214, "ES");
        FALLBACK.put(216, "HU");
        FALLBACK.put(218, "BA");
        FALLBACK.put(219, "HR");
        FALLBACK.put(220, "RS");
        FALLBACK.put(222, "IT");
        FALLBACK.put(226, "RO");
        FALLBACK.put(228, "CH");
        FALLBACK.put(230, "CZ");
        FALLBACK.put(231, "SK");
        FALLBACK.put(232, "AT");
        FALLBACK.put(234, "GB");
        FALLBACK.put(235, "GB");
        FALLBACK.put(238, "DK");
        FALLBACK.put(240, "SE");
        FALLBACK.put(242, "NO");
        FALLBACK.put(244, "FI");
        FALLBACK.put(246, "LT");
        FALLBACK.put(247, "LV");
        FALLBACK.put(248, "EE");
        FALLBACK.put(250, "RU");
        FALLBACK.put(255, "UA");
        FALLBACK.put(260, "PL");
        FALLBACK.put(262, "DE");
        FALLBACK.put(266, "GI");
        FALLBACK.put(268, "PT");
        FALLBACK.put(270, "LU");
        FALLBACK.put(272, "IE");
        FALLBACK.put(274, "IS");
        FALLBACK.put(276, "AL");
        FALLBACK.put(278, "MT");
        FALLBACK.put(280, "CY");
        FALLBACK.put(282, "GE");
        FALLBACK.put(283, "AM");
        FALLBACK.put(284, "BG");
        FALLBACK.put(286, "TR");
        FALLBACK.put(288, "FO");
        FALLBACK.put(290, "GL");
        FALLBACK.put(292, "SM");
        FALLBACK.put(293, "SI");
        FALLBACK.put(294, "MK");
        FALLBACK.put(295, "LI");
        FALLBACK.put(297, "ME");
        FALLBACK.put(302, "CA");
        FALLBACK.put(308, "PM");
        FALLBACK.put(310, "US");
        FALLBACK.put(311, "US");
        FALLBACK.put(312, "US");
        FALLBACK.put(313, "US");
        FALLBACK.put(314, "US");
        FALLBACK.put(315, "US");
        FALLBACK.put(316, "US");
        FALLBACK.put(330, "PR");
        FALLBACK.put(334, "MX");
        FALLBACK.put(338, "JM");
        FALLBACK.put(340, "GP");
        FALLBACK.put(342, "BB");
        FALLBACK.put(344, "AG");
        FALLBACK.put(346, "KY");
        FALLBACK.put(348, "VG");
        FALLBACK.put(350, "BM");
        FALLBACK.put(352, "GD");
        FALLBACK.put(354, "MS");
        FALLBACK.put(356, "KN");
        FALLBACK.put(358, "LC");
        FALLBACK.put(360, "VC");
        FALLBACK.put(362, "CW");
        FALLBACK.put(364, "BS");
        FALLBACK.put(365, "AI");
        FALLBACK.put(366, "DM");
        FALLBACK.put(368, "CU");
        FALLBACK.put(370, "DO");
        FALLBACK.put(372, "HT");
        FALLBACK.put(374, "TT");
        FALLBACK.put(376, "TC");
        FALLBACK.put(400, "AZ");
        FALLBACK.put(401, "KZ");
        FALLBACK.put(402, "BT");
        FALLBACK.put(404, "IN");
        FALLBACK.put(405, "IN");
        FALLBACK.put(406, "IN");
        FALLBACK.put(410, "PK");
        FALLBACK.put(412, "AF");
        FALLBACK.put(413, "LK");
        FALLBACK.put(414, "MM");
        FALLBACK.put(415, "LB");
        FALLBACK.put(416, "JO");
        FALLBACK.put(417, "SY");
        FALLBACK.put(418, "IQ");
        FALLBACK.put(419, "KW");
        FALLBACK.put(420, "SA");
        FALLBACK.put(421, "YE");
        FALLBACK.put(422, "OM");
        FALLBACK.put(424, "AE");
        FALLBACK.put(425, "IL");
        FALLBACK.put(426, "BH");
        FALLBACK.put(427, "QA");
        FALLBACK.put(428, "MN");
        FALLBACK.put(429, "NP");
        FALLBACK.put(430, "AE");
        FALLBACK.put(431, "AE");
        FALLBACK.put(432, "IR");
        FALLBACK.put(434, "UZ");
        FALLBACK.put(436, "TJ");
        FALLBACK.put(437, "KG");
        FALLBACK.put(438, "TM");
        FALLBACK.put(440, "JP");
        FALLBACK.put(441, "JP");
        FALLBACK.put(450, "KR");
        FALLBACK.put(452, "VN");
        FALLBACK.put(454, "HK");
        FALLBACK.put(455, "MO");
        FALLBACK.put(456, "KH");
        FALLBACK.put(457, "LA");
        FALLBACK.put(460, "CN");
        FALLBACK.put(461, "CN");
        FALLBACK.put(466, "TW");
        FALLBACK.put(467, "KP");
        FALLBACK.put(470, "BD");
        FALLBACK.put(472, "MV");
        FALLBACK.put(502, "MY");
        FALLBACK.put(505, "AU");
        FALLBACK.put(510, "ID");
        FALLBACK.put(514, "TL");
        FALLBACK.put(515, "PH");
        FALLBACK.put(520, "TH");
        FALLBACK.put(525, "SG");
        FALLBACK.put(528, "BN");
        FALLBACK.put(530, "NZ");
        FALLBACK.put(536, "NR");
        FALLBACK.put(537, "PG");
        FALLBACK.put(539, "TO");
        FALLBACK.put(540, "SB");
        FALLBACK.put(541, "VU");
        FALLBACK.put(542, "FJ");
        FALLBACK.put(543, "WF");
        FALLBACK.put(544, "AS");
        FALLBACK.put(545, "KI");
        FALLBACK.put(546, "NC");
        FALLBACK.put(547, "PF");
        FALLBACK.put(548, "CK");
        FALLBACK.put(549, "WS");
        FALLBACK.put(550, "FM");
        FALLBACK.put(551, "MH");
        FALLBACK.put(552, "PW");
        FALLBACK.put(553, "TV");
        FALLBACK.put(554, "TK");
        FALLBACK.put(555, "NU");
        FALLBACK.put(602, "EG");
        FALLBACK.put(603, "DZ");
        FALLBACK.put(604, "MA");
        FALLBACK.put(605, "TN");
        FALLBACK.put(606, "LY");
        FALLBACK.put(607, "GM");
        FALLBACK.put(608, "SN");
        FALLBACK.put(609, "MR");
        FALLBACK.put(610, "ML");
        FALLBACK.put(611, "GN");
        FALLBACK.put(612, "CI");
        FALLBACK.put(613, "BF");
        FALLBACK.put(614, "NE");
        FALLBACK.put(615, "TG");
        FALLBACK.put(616, "BJ");
        FALLBACK.put(617, "MU");
        FALLBACK.put(618, "LR");
        FALLBACK.put(619, "SL");
        FALLBACK.put(620, "GH");
        FALLBACK.put(621, "NG");
        FALLBACK.put(622, "TD");
        FALLBACK.put(623, "CF");
        FALLBACK.put(624, "CM");
        FALLBACK.put(625, "CV");
        FALLBACK.put(626, "ST");
        FALLBACK.put(627, "GQ");
        FALLBACK.put(628, "GA");
        FALLBACK.put(629, "CG");
        FALLBACK.put(630, "CD");
        FALLBACK.put(631, "AO");
        FALLBACK.put(632, "GW");
        FALLBACK.put(633, "SC");
        FALLBACK.put(634, "SD");
        FALLBACK.put(635, "RW");
        FALLBACK.put(636, "ET");
        FALLBACK.put(637, "SO");
        FALLBACK.put(638, "DJ");
        FALLBACK.put(639, "KE");
        FALLBACK.put(640, "TZ");
        FALLBACK.put(641, "UG");
        FALLBACK.put(642, "BI");
        FALLBACK.put(643, "MZ");
        FALLBACK.put(645, "ZM");
        FALLBACK.put(646, "MG");
        FALLBACK.put(647, "RE");
        FALLBACK.put(648, "ZW");
        FALLBACK.put(649, "NA");
        FALLBACK.put(650, "MW");
        FALLBACK.put(651, "LS");
        FALLBACK.put(652, "BW");
        FALLBACK.put(653, "SZ");
        FALLBACK.put(654, "KM");
        FALLBACK.put(655, "ZA");
        FALLBACK.put(657, "ER");
        FALLBACK.put(658, "SH");
        FALLBACK.put(659, "SS");
        FALLBACK.put(702, "BZ");
        FALLBACK.put(704, "GT");
        FALLBACK.put(706, "SV");
        FALLBACK.put(708, "HN");
        FALLBACK.put(710, "NI");
        FALLBACK.put(712, "CR");
        FALLBACK.put(714, "PA");
        FALLBACK.put(716, "PE");
        FALLBACK.put(722, "AR");
        FALLBACK.put(724, "BR");
        FALLBACK.put(730, "CL");
        FALLBACK.put(732, "CO");
        FALLBACK.put(734, "VE");
        FALLBACK.put(736, "BO");
        FALLBACK.put(738, "GY");
        FALLBACK.put(740, "EC");
        FALLBACK.put(742, "GF");
        FALLBACK.put(744, "PY");
        FALLBACK.put(746, "SR");
        FALLBACK.put(748, "UY");
        FALLBACK.put(750, "FK");
        FALLBACK.put(901, "ZZ");
        FALLBACK.put(902, "ZZ");
        FALLBACK.put(991, "ZZ");
    }

    private MccTable() {
    }

    public static String countryCodeForMcc(int mcc) {
        try {
            Class<?> clazz = Class.forName("com.android.internal.telephony.MccTable");
            Method method = clazz.getDeclaredMethod("countryCodeForMcc", int.class);
            method.setAccessible(true);
            Object value = method.invoke(null, mcc);
            if (value instanceof String && !((String) value).isEmpty()) {
                return (String) value;
            }
        } catch (Throwable ignored) {
        }
        String country = FALLBACK.get(mcc);
        return country != null ? country : "";
    }

    public static String countryCodeForMcc(String mcc) {
        if (mcc == null || mcc.isEmpty()) {
            return "";
        }
        try {
            Class<?> clazz = Class.forName("com.android.internal.telephony.MccTable");
            Method method = clazz.getDeclaredMethod("countryCodeForMcc", String.class);
            method.setAccessible(true);
            Object value = method.invoke(null, mcc);
            if (value instanceof String && !((String) value).isEmpty()) {
                return (String) value;
            }
        } catch (Throwable ignored) {
        }
        try {
            return countryCodeForMcc(Integer.parseInt(mcc));
        } catch (NumberFormatException ignored) {
            return "";
        }
    }
}
