package site.zvolcan.countrytags.data;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public enum Country {

    AFGHANISTAN("Afghanistan", "AF", "<#009900>#ᴀ<#D32011>ꜰ<#009900>ɢ"),
    ALBANIA("Albania", "AL", "<#DA291C>#ᴀ<#000000>ʟ<#DA291C>ʙ"),
    ALGERIA("Algeria", "DZ", "<#006233>#ᴅ<#FFFFFF>ᴢ<#D21034>ᴀ"),
    ANDORRA("Andorra", "AD", "<#10069F>#ᴀ<#FEDD00>ɴ<#D50032>ᴅ"),
    ANGOLA("Angola", "AO", "<#CC092F>#ᴀ<#FFCB00>ɢ<#CC092F>ᴏ"),
    ANTIGUA_AND_BARBUDA("Antigua and Barbuda", "AG", "<#CE1126>#ᴀ<#FCD116>ᴛ<#0072C6>ɢ"),
    ARGENTINA("Argentina", "AR", "<#51B9D4>#ᴀ<#C1A427>ʀ<#51B9D4>ɢ"),
    ARMENIA("Armenia", "AM", "<#D90012>#ᴀ<#0033A0>ʀ<#F2A800>ᴍ"),
    AUSTRALIA("Australia", "AU", "<#012169>#ᴀ<#E4002B>ᴜ<#FFFFFF>ꜱ"),
    AUSTRIA("Austria", "AT", "<#EF3340>#ᴀ<#FFFFFF>ᴜ<#EF3340>ᴛ"),
    AZERBAIJAN("Azerbaijan", "AZ", "<#00B5E2>#ᴀ<#EF3340>ᴢ<#509E2F>ᴇ"),
    BAHAMAS("Bahamas", "BS", "<#00778B>#ʙ<#FFC72C>ʜ<#00778B>ꜱ"),
    BAHRAIN("Bahrain", "BH", "<#CE1126>#ʙ<#FFFFFF>ʜ<#CE1126>ʀ"),
    BANGLADESH("Bangladesh", "BD", "<#006A4E>#ʙ<#F42A41>ɢ<#006A4E>ᴅ"),
    BARBADOS("Barbados", "BB", "<#00267F>#ʙ<#FFC726>ʀ<#00267F>ʙ"),
    BELARUS("Belarus", "BY", "<#CE1720>#ʙ<#007C30>ʟ<#CE1720>ʀ"),
    BELGIUM("Belgium", "BE", "<#000000>#ʙ<#FDDA24>ᴇ<#EF3340>ʟ"),
    BELIZE("Belize", "BZ", "<#003F87>#ʙ<#CE1126>ʟ<#003F87>ᴢ"),
    BENIN("Benin", "BJ", "<#008751>#ʙ<#FCD116>ᴇ<#E8112D>ɴ"),
    BHUTAN("Bhutan", "BT", "<#FFD520>#ʙ<#FF6720>ᴛ<#FFD520>ɴ"),
    BOLIVIA("Bolivia", "BO", "<#D52B1E>#ʙ<#F9E300>ᴏ<#007934>ʟ"),
    BOSNIA_AND_HERZEGOVINA("Bosnia and Herzegovina", "BA", "<#002F6C>#ʙ<#FECB00>ɪ<#002F6C>ʜ"),
    BOTSWANA("Botswana", "BW", "<#6DA9D2>#ʙ<#000000>ᴡ<#6DA9D2>ᴀ"),
    BRAZIL("Brazil", "BR", "<#009739>#ʙ<#FEDD00>ʀ<#012169>ᴀ"),
    BRUNEI("Brunei", "BN", "<#F7E017>#ʙ<#FFFFFF>ʀ<#000000>ɴ"),
    BULGARIA("Bulgaria", "BG", "<#FFFFFF>#ʙ<#00966E>ɢ<#D62612>ʀ"),
    BURKINA_FASO("Burkina Faso", "BF", "<#EF2B2D>#ʙ<#009E49>ꜰ<#FCD116>ᴀ"),
    BURUNDI("Burundi", "BI", "<#CE1126>#ʙ<#FFFFFF>ᴅ<#1EB53A>ɪ"),
    CABO_VERDE("Cabo Verde", "CV", "<#003893>#ᴄ<#FFFFFF>ᴘ<#CF2027>ᴠ"),
    CAMBODIA("Cambodia", "KH", "<#032EA1>#ᴋ<#E00025>ʜ<#032EA1>ᴍ"),
    CAMEROON("Cameroon", "CM", "<#007A5E>#ᴄ<#CE1126>ᴍ<#FCD116>ʀ"),
    CANADA("Canada", "CA", "<#D80621>#ᴄ<#FFFFFF>ᴀ<#D80621>ɴ"),
    CENTRAL_AFRICAN_REPUBLIC("Central African Republic", "CF", "<#003082>#ᴄ<#FFCE00>ᴀ<#289728>ꜰ"),
    CHAD("Chad", "TD", "<#002664>#ᴛ<#FECB00>ᴄ<#C60C30>ᴅ"),
    CHILE("Chile", "CL", "<#D52B1E>#ᴄ<#FFFFFF>ʜ<#0039A6>ʟ"),
    CHINA("China", "CN", "<#EE1C25>#ᴄ<#FFFF00>ʜ<#EE1C25>ɴ"),
    COLOMBIA("Colombia", "CO", "<#FCD116>#ᴄ<#003893>ᴏ<#CE1126>ʟ"),
    COMOROS("Comoros", "KM", "<#FFC61E>#ᴄ<#3A75C4>ᴏ<#CE1126>ᴍ"),
    CONGO("Congo", "CG", "<#009543>#ᴄ<#FBDE4A>ᴏ<#DC241F>ɢ"),
    CONGO_DEMOCRATIC_REPUBLIC("Democratic Republic of the Congo", "CD", "<#007FFF>#ᴄ<#F7D618>ᴏ<#CE1021>ᴅ"),
    COSTA_RICA("Costa Rica", "CR", "<#002B7F>#ᴄ<#CE1126>ʀ<#002B7F>ɪ"),
    COTE_DIVOIRE("Cote d'Ivoire", "CI", "<#FF8200>#ᴄ<#FFFFFF>ɪ<#009A44>ᴠ"),
    CROATIA("Croatia", "HR", "<#FF0000>#ʜ<#FFFFFF>ʀ<#171796>ᴠ"),
    CUBA("Cuba", "CU", "<#002A8F>#ᴄ<#CF142B>ᴜ<#002A8F>ʙ"),
    CYPRUS("Cyprus", "CY", "<#D57800>#ᴄ<#4E5B31>ʏ<#D57800>ᴘ"),
    CZECHIA("Czechia", "CZ", "<#FFFFFF>#ᴄ<#D7141A>ᴢ<#11457E>ᴇ"),
    DENMARK("Denmark", "DK", "<#C8102E>#ᴅ<#FFFFFF>ɴ<#C8102E>ᴋ"),
    DJIBOUTI("Djibouti", "DJ", "<#6AB2E7>#ᴅ<#12AD2B>ᴊ<#FFFFFF>ɪ"),
    DOMINICA("Dominica", "DM", "<#006B3F>#ᴅ<#FCD116>ᴍ<#006B3F>ᴀ"),
    DOMINICAN_REPUBLIC("Dominican Republic", "DO", "<#002D62>#ᴅ<#CE1126>ᴏ<#002D62>ᴍ"),
    ECUADOR("Ecuador", "EC", "<#FFD100>#ᴇ<#0072CE>ᴄ<#EF3340>ᴜ"),
    EGYPT("Egypt", "EG", "<#CE1126>#ᴇ<#FFFFFF>ɢ<#000000>ʏ"),
    EL_SALVADOR("El Salvador", "SV", "<#0F47AF>#ꜱ<#FFFFFF>ʟ<#0F47AF>ᴠ"),
    EQUATORIAL_GUINEA("Equatorial Guinea", "GQ", "<#3E9A00>#ɢ<#FFFFFF>ɴ<#E32118>ǫ"),
    ERITREA("Eritrea", "ER", "<#EA0437>#ᴇ<#12AD2B>ʀ<#4189DD>ɪ"),
    ESTONIA("Estonia", "EE", "<#0072CE>#ᴇ<#000000>ꜱ<#FFFFFF>ᴛ"),
    ESWATINI("Eswatini", "SZ", "<#3E5EB9>#ꜱ<#FFD900>ᴡ<#B10C0C>ᴢ"),
    ETHIOPIA("Ethiopia", "ET", "<#078930>#ᴇ<#FCDD09>ᴛ<#DA121A>ʜ"),
    FIJI("Fiji", "FJ", "<#68BFE5>#ꜰ<#012169>ᴊ<#68BFE5>ɪ"),
    FINLAND("Finland", "FI", "<#FFFFFF>#ꜰ<#002F6C>ɪ<#FFFFFF>ɴ"),
    FRANCE("France", "FR", "<#0055A4>#ꜰ<#FFFFFF>ʀ<#EF4135>ᴀ"),
    GABON("Gabon", "GA", "<#009E60>#ɢ<#FCD116>ᴀ<#3A75C4>ʙ"),
    GAMBIA("Gambia", "GM", "<#CE1126>#ɢ<#0C1C8C>ᴍ<#3A7728>ʙ"),
    GEORGIA("Georgia", "GE", "<#FFFFFF>#ɢ<#FF0000>ᴇ<#FFFFFF>ᴏ"),
    GERMANY("Germany", "DE", "<#000000>#ᴅ<#DD0000>ᴇ<#FFCE00>ᴜ"),
    GHANA("Ghana", "GH", "<#CE1126>#ɢ<#FCD116>ʜ<#006B3F>ᴀ"),
    GREECE("Greece", "GR", "<#0D5EAF>#ɢ<#FFFFFF>ʀ<#0D5EAF>ᴄ"),
    GRENADA("Grenada", "GD", "<#CE1126>#ɢ<#FCD116>ʀ<#007A5E>ᴅ"),
    GUATEMALA("Guatemala", "GT", "<#4997D0>#ɢ<#FFFFFF>ᴛ<#4997D0>ᴍ"),
    GUINEA("Guinea", "GN", "<#CE1126>#ɢ<#FCD116>ɪ<#009460>ɴ"),
    GUINEA_BISSAU("Guinea-Bissau", "GW", "<#CE1126>#ɢ<#FCD116>ɴ<#009E49>ʙ"),
    GUYANA("Guyana", "GY", "<#009E49>#ɢ<#FCD116>ᴜ<#CE1126>ʏ"),
    HAITI("Haiti", "HT", "<#00209F>#ʜ<#D21034>ᴛ<#00209F>ɪ"),
    HONDURAS("Honduras", "HN", "<#0073CF>#ʜ<#FFFFFF>ɴ<#0073CF>ᴅ"),
    HUNGARY("Hungary", "HU", "<#C8102E>#ʜ<#FFFFFF>ᴜ<#00843D>ɴ"),
    ICELAND("Iceland", "IS", "<#02529C>#ɪ<#FFFFFF>ꜱ<#DC1E35>ʟ"),
    INDIA("India", "IN", "<#FF9933>#ɪ<#FFFFFF>ɴ<#138808>ᴅ"),
    INDONESIA("Indonesia", "ID", "<#CE1126>#ɪ<#FFFFFF>ᴅ<#CE1126>ɴ"),
    IRAN("Iran", "IR", "<#239F40>#ɪ<#FFFFFF>ʀ<#DA0000>ɴ"),
    IRAQ("Iraq", "IQ", "<#CE1126>#ɪ<#FFFFFF>ʀ<#000000>ǫ"),
    IRELAND("Ireland", "IE", "<#169B62>#ɪ<#FFFFFF>ʀ<#FF883E>ʟ"),
    ISRAEL("Israel", "IL", "<#0038B8>#ɪ<#FFFFFF>ꜱ<#0038B8>ʀ"),
    ITALY("Italy", "IT", "<#008C45>#ɪ<#FFFFFF>ᴛ<#CD212A>ᴀ"),
    JAMAICA("Jamaica", "JM", "<#009B3A>#ᴊ<#FED100>ᴀ<#000000>ᴍ"),
    JAPAN("Japan", "JP", "<#FFFFFF>#ᴊ<#BC002D>ᴘ<#FFFFFF>ɴ"),
    JORDAN("Jordan", "JO", "<#000000>#ᴊ<#CE1126>ᴏ<#007A3D>ʀ"),
    KAZAKHSTAN("Kazakhstan", "KZ", "<#00AFCA>#ᴋ<#FEC50C>ᴀ<#00AFCA>ᴢ"),
    KENYA("Kenya", "KE", "<#000000>#ᴋ<#BB0000>ᴇ<#006600>ɴ"),
    KIRIBATI("Kiribati", "KI", "<#CE1126>#ᴋ<#FCD116>ɪ<#003F87>ʀ"),
    KOREA_NORTH("North Korea", "KP", "<#024FA2>#ᴘ<#ED1C27>ʀ<#024FA2>ᴋ"),
    KOREA_SOUTH("South Korea", "KR", "<#CD2E3A>#ᴋ<#0047A0>ᴏ<#000000>ʀ"),
    KOSOVO("Kosovo", "XK", "<#244AA5>#ᴋ<#D0A650>ᴏ<#244AA5>ꜱ"),
    KUWAIT("Kuwait", "KW", "<#007A3D>#ᴋ<#FFFFFF>ᴡ<#CE1126>ᴛ"),
    KYRGYZSTAN("Kyrgyzstan", "KG", "<#E8112D>#ᴋ<#FFEF00>ɢ<#E8112D>ᴢ"),
    LAOS("Laos", "LA", "<#CE1126>#ʟ<#002868>ᴀ<#CE1126>ᴏ"),
    LATVIA("Latvia", "LV", "<#9E3039>#ʟ<#FFFFFF>ᴠ<#9E3039>ᴀ"),
    LEBANON("Lebanon", "LB", "<#ED1C24>#ʟ<#FFFFFF>ʙ<#00A651>ɴ"),
    LESOTHO("Lesotho", "LS", "<#00209F>#ʟ<#FFFFFF>ꜱ<#009543>ᴏ"),
    LIBERIA("Liberia", "LR", "<#BF0A30>#ʟ<#FFFFFF>ʙ<#002868>ʀ"),
    LIBYA("Libya", "LY", "<#E70013>#ʟ<#000000>ʙ<#239E46>ʏ"),
    LIECHTENSTEIN("Liechtenstein", "LI", "<#002B7F>#ʟ<#CE1126>ɪ<#FFD83D>ᴇ"),
    LITHUANIA("Lithuania", "LT", "<#FDB913>#ʟ<#006A44>ᴛ<#C1272D>ᴜ"),
    LUXEMBOURG("Luxembourg", "LU", "<#EF3340>#ʟ<#FFFFFF>ᴜ<#00A2E1>x"),
    MADAGASCAR("Madagascar", "MG", "<#FFFFFF>#ᴍ<#FC3D32>ᴅ<#007E3A>ɢ"),
    MALAWI("Malawi", "MW", "<#000000>#ᴍ<#CE1126>ᴡ<#339E35>ɪ"),
    MALAYSIA("Malaysia", "MY", "<#CC0001>#ᴍ<#FFFFFF>ʏ<#010066>ꜱ"),
    MALDIVES("Maldives", "MV", "<#D21034>#ᴍ<#007E3A>ᴅ<#FFFFFF>ᴠ"),
    MALI("Mali", "ML", "<#14B53A>#ᴍ<#FCD116>ʟ<#CE1126>ɪ"),
    MALTA("Malta", "MT", "<#FFFFFF>#ᴍ<#CF142B>ʟ<#FFFFFF>ᴛ"),
    MARSHALL_ISLANDS("Marshall Islands", "MH", "<#003893>#ᴍ<#DD7500>ʜ<#FFFFFF>ʟ"),
    MAURITANIA("Mauritania", "MR", "<#006233>#ᴍ<#FFC400>ʀ<#006233>ᴛ"),
    MAURITIUS("Mauritius", "MU", "<#EA2839>#ᴍ<#1A206D>ᴜ<#FFD500>ꜱ"),
    MEXICO("Mexico", "MX", "<#006847>#ᴍ<#FFFFFF>ᴇ<#CE1126>x"),
    MICRONESIA("Micronesia", "FM", "<#75B2DD>#ꜰ<#FFFFFF>ꜱ<#75B2DD>ᴍ"),
    MOLDOVA("Moldova", "MD", "<#0046AE>#ᴍ<#FFD200>ᴅ<#CC092F>ᴀ"),
    MONACO("Monaco", "MC", "<#CE1126>#ᴍ<#FFFFFF>ᴄ<#CE1126>ᴏ"),
    MONGOLIA("Mongolia", "MN", "<#C4272F>#ᴍ<#015197>ɴ<#C4272F>ɢ"),
    MONTENEGRO("Montenegro", "ME", "<#C40308>#ᴍ<#D3AE3B>ɴ<#C40308>ᴇ"),
    MOROCCO("Morocco", "MA", "<#C1272D>#ᴍ<#006233>ᴀ<#C1272D>ʀ"),
    MOZAMBIQUE("Mozambique", "MZ", "<#009739>#ᴍ<#000000>ᴏ<#FFCA00>ᴢ"),
    MYANMAR("Myanmar", "MM", "<#FECB00>#ᴍ<#34B233>ᴍ<#EA2839>ʀ"),
    NAMIBIA("Namibia", "NA", "<#003580>#ɴ<#D21034>ᴀ<#009543>ᴍ"),
    NAURU("Nauru", "NR", "<#002B7F>#ɴ<#FFC61E>ʀ<#002B7F>ᴜ"),
    NEPAL("Nepal", "NP", "<#DC143C>#ɴ<#003893>ᴘ<#DC143C>ʟ"),
    NETHERLANDS("Netherlands", "NL", "<#AE1C28>#ɴ<#FFFFFF>ʟ<#21468B>ᴅ"),
    NEW_ZEALAND("New Zealand", "NZ", "<#012169>#ɴ<#C8102E>ᴢ<#012169>ʟ"),
    NICARAGUA("Nicaragua", "NI", "<#0067C6>#ɴ<#FFFFFF>ɪ<#0067C6>ᴄ"),
    NIGER("Niger", "NE", "<#E05206>#ɴ<#FFFFFF>ᴇ<#0DB02B>ʀ"),
    NIGERIA("Nigeria", "NG", "<#008751>#ɴ<#FFFFFF>ɢ<#008751>ᴀ"),
    NORTH_MACEDONIA("North Macedonia", "MK", "<#D20000>#ᴍ<#FFE600>ᴋ<#D20000>ᴅ"),
    NORWAY("Norway", "NO", "<#BA0C2F>#ɴ<#FFFFFF>ᴏ<#00205B>ʀ"),
    OMAN("Oman", "OM", "<#C8102E>#ᴏ<#FFFFFF>ᴍ<#009A44>ɴ"),
    PAKISTAN("Pakistan", "PK", "<#01411C>#ᴘ<#FFFFFF>ᴀ<#01411C>ᴋ"),
    PALAU("Palau", "PW", "<#4AADD6>#ᴘ<#FFDE00>ʟ<#4AADD6>ᴡ"),
    PALESTINE("Palestine", "PS", "<#000000>#ᴘ<#CE1126>ꜱ<#007A3D>ᴇ"),
    PANAMA("Panama", "PA", "<#D21034>#ᴘ<#FFFFFF>ᴀ<#005293>ɴ"),
    PAPUA_NEW_GUINEA("Papua New Guinea", "PG", "<#CE1126>#ᴘ<#000000>ɴ<#FCD116>ɢ"),
    PARAGUAY("Paraguay", "PY", "<#D52B1E>#ᴘ<#FFFFFF>ʀ<#0038A8>ʏ"),
    PERU("Peru", "PE", "<#D91023>#ᴘ<#FFFFFF>ᴇ<#D91023>ʀ"),
    PHILIPPINES("Philippines", "PH", "<#0038A8>#ᴘ<#CE1126>ʜ<#FCD116>ʟ"),
    POLAND("Poland", "PL", "<#FFFFFF>#ᴘ<#DC143C>ᴏ<#FFFFFF>ʟ"),
    PORTUGAL("Portugal", "PT", "<#046A38>#ᴘ<#DA291C>ʀ<#FFE900>ᴛ"),
    PUERTO_RICO("Puerto Rico", "PR", "<#EF3340>#ᴘ<#FFFFFF>ʀ<#0050F0>ɪ"),
    QATAR("Qatar", "QA", "<#8A1538>#ǫ<#FFFFFF>ᴀ<#8A1538>ᴛ"),
    ROMANIA("Romania", "RO", "<#002B7F>#ʀ<#FCD116>ᴏ<#CE1126>ᴜ"),
    RUSSIA("Russia", "RU", "<#FFFFFF>#ʀ<#0033A0>ᴜ<#DA291C>ꜱ"),
    RWANDA("Rwanda", "RW", "<#00A1DE>#ʀ<#FAD201>ᴡ<#20603D>ᴀ"),
    SAINT_KITTS_AND_NEVIS("Saint Kitts and Nevis", "KN", "<#009E49>#ᴋ<#FCD116>ɴ<#CE1126>ᴀ"),
    SAINT_LUCIA("Saint Lucia", "LC", "<#66CCFF>#ʟ<#FCD116>ᴄ<#000000>ᴀ"),
    SAINT_VINCENT_AND_THE_GRENADINES("Saint Vincent and the Grenadines", "VC", "<#0072C6>#ᴠ<#FCD116>ᴄ<#009E60>ᴛ"),
    SAMOA("Samoa", "WS", "<#CE1126>#ᴡ<#002B7F>ꜱ<#CE1126>ᴍ"),
    SAN_MARINO("San Marino", "SM", "<#FFFFFF>#ꜱ<#5EB6E4>ᴍ<#FFFFFF>ʀ"),
    SAO_TOME_AND_PRINCIPE("Sao Tome and Principe", "ST", "<#12AD2B>#ꜱ<#FFCE00>ᴛ<#D21034>ᴘ"),
    SAUDI_ARABIA("Saudi Arabia", "SA", "<#006C35>#ꜱ<#FFFFFF>ᴀ<#006C35>ᴜ"),
    SENEGAL("Senegal", "SN", "<#00853F>#ꜱ<#FDEF42>ᴇ<#E31B23>ɴ"),
    SERBIA("Serbia", "RS", "<#C6363C>#ꜱ<#0C4076>ʀ<#FFFFFF>ʙ"),
    SEYCHELLES("Seychelles", "SC", "<#003F87>#ꜱ<#FCD856>ʏ<#D62828>ᴄ"),
    SIERRA_LEONE("Sierra Leone", "SL", "<#1EB53A>#ꜱ<#FFFFFF>ʟ<#0072C6>ᴇ"),
    SINGAPORE("Singapore", "SG", "<#EF3340>#ꜱ<#FFFFFF>ɢ<#EF3340>ᴘ"),
    SLOVAKIA("Slovakia", "SK", "<#FFFFFF>#ꜱ<#0B4EA2>ᴠ<#EE1C25>ᴋ"),
    SLOVENIA("Slovenia", "SI", "<#FFFFFF>#ꜱ<#005DA4>ᴠ<#ED1C24>ɴ"),
    SOLOMON_ISLANDS("Solomon Islands", "SB", "<#0051BA>#ꜱ<#FCD116>ʟ<#215B33>ʙ"),
    SOMALIA("Somalia", "SO", "<#4189DD>#ꜱ<#FFFFFF>ᴏ<#4189DD>ᴍ"),
    SOUTH_AFRICA("South Africa", "ZA", "<#007749>#ᴢ<#FFB612>ᴀ<#E03C31>ꜰ"),
    SOUTH_SUDAN("South Sudan", "SS", "<#000000>#ꜱ<#DA121A>ꜱ<#078930>ᴅ"),
    SPAIN("Spain", "ES", "<#AA151B>#ᴇ<#F1BF00>ꜱ<#AA151B>ᴘ"),
    SRI_LANKA("Sri Lanka", "LK", "<#8D153A>#ʟ<#EB7400>ᴋ<#00534E>ᴀ"),
    SUDAN("Sudan", "SD", "<#D21034>#ꜱ<#FFFFFF>ᴅ<#000000>ɴ"),
    SURINAME("Suriname", "SR", "<#377E3F>#ꜱ<#B40A2D>ᴜ<#377E3F>ʀ"),
    SWEDEN("Sweden", "SE", "<#006AA7>#ꜱ<#FECC02>ᴡ<#006AA7>ᴇ"),
    SWITZERLAND("Switzerland", "CH", "<#DA291C>#ᴄ<#FFFFFF>ʜ<#DA291C>ᴇ"),
    SYRIA("Syria", "SY", "<#CE1126>#ꜱ<#FFFFFF>ʏ<#000000>ʀ"),
    TAIWAN("Taiwan", "TW", "<#FE0000>#ᴛ<#000095>ᴡ<#FE0000>ɴ"),
    TAJIKISTAN("Tajikistan", "TJ", "<#CC0000>#ᴛ<#FFFFFF>ᴊ<#006600>ᴋ"),
    TANZANIA("Tanzania", "TZ", "<#1EB53A>#ᴛ<#00A3DD>ᴢ<#000000>ᴀ"),
    THAILAND("Thailand", "TH", "<#A51931>#ᴛ<#FFFFFF>ʜ<#2D2A4A>ᴀ"),
    TIMOR_LESTE("Timor-Leste", "TL", "<#DC241F>#ᴛ<#FFC726>ʟ<#000000>ꜱ"),
    TOGO("Togo", "TG", "<#006A4E>#ᴛ<#FFCE00>ɢ<#D21034>ᴏ"),
    TONGA("Tonga", "TO", "<#C10000>#ᴛ<#FFFFFF>ᴏ<#C10000>ɴ"),
    TRINIDAD_AND_TOBAGO("Trinidad and Tobago", "TT", "<#DA1A35>#ᴛ<#FFFFFF>ᴛ<#000000>ᴏ"),
    TUNISIA("Tunisia", "TN", "<#E70013>#ᴛ<#FFFFFF>ᴜ<#E70013>ɴ"),
    TURKEY("Turkey", "TR", "<#E30A17>#ᴛ<#FFFFFF>ᴜ<#E30A17>ʀ"),
    TURKMENISTAN("Turkmenistan", "TM", "<#00843D>#ᴛ<#D22630>ᴋ<#00843D>ᴍ"),
    TUVALU("Tuvalu", "TV", "<#5B97B1>#ᴛ<#FFCE00>ᴜ<#5B97B1>ᴠ"),
    UGANDA("Uganda", "UG", "<#000000>#ᴜ<#FCDC04>ɢ<#D90000>ᴀ"),
    UKRAINE("Ukraine", "UA", "<#005BBB>#ᴜ<#FFD500>ᴋ<#005BBB>ʀ"),
    UNITED_ARAB_EMIRATES("United Arab Emirates", "AE", "<#00732F>#ᴀ<#FF0000>ʀ<#000000>ᴇ"),
    UNITED_KINGDOM("United Kingdom", "GB", "<#012169>#ɢ<#FFFFFF>ʙ<#C8102E>ʀ"),
    UNITED_STATES("United States", "US", "<#B22234>#ᴜ<#FFFFFF>ꜱ<#3C3B6E>ᴀ"),
    URUGUAY("Uruguay", "UY", "<#0038A8>#ᴜ<#FFFFFF>ʀ<#FCD116>ʏ"),
    UZBEKISTAN("Uzbekistan", "UZ", "<#0099B5>#ᴜ<#FFFFFF>ᴢ<#1EB53A>ʙ"),
    VANUATU("Vanuatu", "VU", "<#D21034>#ᴠ<#FDCE12>ᴜ<#009543>ᴛ"),
    VATICAN_CITY("Vatican City", "VA", "<#FFE000>#ᴠ<#FFFFFF>ᴀ<#FFE000>ᴛ"),
    VENEZUELA("Venezuela", "VE", "<#FFCC00>#ᴠ<#00247D>ᴇ<#CF142B>ɴ"),
    VIETNAM("Vietnam", "VN", "<#DA251D>#ᴠ<#FFFF00>ɴ<#DA251D>ᴍ"),
    YEMEN("Yemen", "YE", "<#CE1126>#ʏ<#FFFFFF>ᴇ<#000000>ᴍ"),
    ZAMBIA("Zambia", "ZM", "<#198A00>#ᴢ<#DE2010>ᴍ<#EF7D00>ʙ"),
    ZIMBABWE("Zimbabwe", "ZW", "<#006400>#ᴢ<#FFD200>ᴡ<#D40000>ᴇ");

    private static final Map<String, Country> BY_CODE = new HashMap<>();

    static {
        for (Country country : values()) {
            BY_CODE.put(country.countryCode, country);
        }
    }

    private final String name;
    private final String countryCode;
    private final String tag;
    private final String emoji;

    Country(String name, String countryCode, String tag) {
        this.name = name;
        this.countryCode = countryCode;
        this.tag = tag;
        this.emoji = toFlagEmoji(countryCode);
    }

    private static String toFlagEmoji(String countryCode) {
        String code = countryCode.toUpperCase();
        int first = Character.codePointAt(code, 0) - 'A' + 0x1F1E6;
        int second = Character.codePointAt(code, 1) - 'A' + 0x1F1E6;
        return new String(Character.toChars(first)) + new String(Character.toChars(second));
    }

    public String getName() {
        return name;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getTag() {
        return tag;
    }

    public String getEmoji() {
        return emoji;
    }

    public static Optional<Country> fromCode(String countryCode) {
        if (countryCode == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(BY_CODE.get(countryCode.toUpperCase()));
    }

}
