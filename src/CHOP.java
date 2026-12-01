public class CHOP
{





    class Register
    {

        int _data;
        public Register()
        {
            this._data = 0;
        }

        public Integer hexToInt(String hex, int errorLine) throws Exception
        {
            try
            {
                return Integer.parseInt(hex, 16);
            }
            catch (Exception _)
            {
                throw new Exception(String.format("Failed Attempt to parse hex value '%s' at line %d of file",
                                                    hex,
                                                    errorLine));
            }
        }

        public void setData(String val, int errorLine) throws Exception
        {
            String Ox = "0x";
            if (val.substring(0,1).equals(Ox))
            {
                //TODO check is 8 bit
                try
                {
                    if (hexToInt(val.substring(2, 3), errorLine) >= 0 && hexToInt(val.substring(2, 3), errorLine) <= 16)
                    {
                        this._data = hexToInt(val.substring(2, 3), errorLine);
                    }
                    else throw new Exception((String.format("""
                                    Failed Attempt to parse hex value '%s' at line %d of file, \
                                    hex is not an 8 bit value.\s
                                   \s""",
                            val,
                            errorLine)));


                }
                catch (Exception _)
                {
                    throw new Exception(String.format("""
                                    Failed Attempt to parse hex value '%s' at line %d of file, \
                                    hex is not an 8 bit value
                                    """,
                            val,
                            errorLine));
                }
            }
            //TODO binary values?
            else
            {
                try
                {
                    if (Integer.parseInt(val) <= 15 && Integer.parseInt(val) >= 0) this._data = Integer.parseInt(val);
                    else throw new Exception((String.format("""
                                    Failed Attempt to parse int value '%s' at line %d of file, \
                                    int is not an 8 bit value. 
                                    """,
                            val,
                            errorLine)));
                }
                catch (Exception _)
                {
                    throw new Exception(String.format("""
                                    Failed Attempt to parse int value '%s' at line %d of file. \
                                    """,
                            val,
                            errorLine));
                }


            }

        }

    }
}
