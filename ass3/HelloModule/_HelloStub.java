package HelloModule;

public class _HelloStub extends org.omg.CORBA.portable.ObjectImpl implements Hello {

    public String print_hello(String s) {
        org.omg.CORBA.portable.InputStream $in = null;
        try {
            org.omg.CORBA.portable.OutputStream $out = _request("print_hello", true);
            $out.write_string(s);
            $in = _invoke($out);
            return $in.read_string();
        } catch (org.omg.CORBA.portable.ApplicationException $ex) {
            $in = $ex.getInputStream();
            throw new org.omg.CORBA.MARSHAL($ex.getId());
        } catch (org.omg.CORBA.portable.RemarshalException $rm) {
            return print_hello(s);
        } finally {
            _releaseReply($in);
        }
    }

    private static String[] __ids = { "IDL:HelloModule/Hello:1.0" };

    public String[] _ids() {
        return __ids.clone();
    }
}
