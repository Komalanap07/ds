package HelloModule;

public abstract class HelloPOA extends org.omg.PortableServer.Servant
        implements HelloOperations, org.omg.CORBA.portable.InvokeHandler {

    private static java.util.Hashtable<String, Integer> _methods = new java.util.Hashtable<>();
    static {
        _methods.put("print_hello", 0);
    }

    public org.omg.CORBA.portable.OutputStream _invoke(String $method,
            org.omg.CORBA.portable.InputStream in,
            org.omg.CORBA.portable.ResponseHandler $rh) {
        org.omg.CORBA.portable.OutputStream out = null;
        Integer __method = _methods.get($method);
        if (__method == null)
            throw new org.omg.CORBA.BAD_OPERATION(0, org.omg.CORBA.CompletionStatus.COMPLETED_MAYBE);
        switch (__method) {
            case 0: {
                String s = in.read_string();
                String $result = print_hello(s);
                out = $rh.createReply();
                out.write_string($result);
                break;
            }
            default:
                throw new org.omg.CORBA.BAD_OPERATION(0, org.omg.CORBA.CompletionStatus.COMPLETED_MAYBE);
        }
        return out;
    }

    private static String[] __ids = { "IDL:HelloModule/Hello:1.0" };

    public String[] _all_interfaces(org.omg.PortableServer.POA poa, byte[] objectId) {
        return __ids.clone();
    }

    public Hello _this() {
        return HelloHelper.narrow(super._this_object());
    }

    public Hello _this(org.omg.CORBA.ORB orb) {
        return HelloHelper.narrow(super._this_object(orb));
    }
}
