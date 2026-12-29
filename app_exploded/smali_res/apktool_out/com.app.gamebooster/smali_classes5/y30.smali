.class public final synthetic Ly30;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final b:Ly30;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Ly30;

    const-string v4, "<init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V"

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-class v2, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;

    const-string v3, "<init>"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Ly30;->b:Ly30;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;

    invoke-direct {v0, p1}, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-object v0
.end method
