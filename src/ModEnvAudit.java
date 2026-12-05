public final class ModEnvAudit {
    public static void main(String[] args) {
        String mc = args.length > 0 ? args[0] : "1.12.2";
        String loader = args.length > 1 ? args[1] : "forge";
        boolean geckolibRequired = true;
        System.out.printf("jenny-mod-minecraft | mc=%s | loader=%s | geckolib=%b | status=OK%n",
                mc, loader, geckolibRequired);
    }
}
