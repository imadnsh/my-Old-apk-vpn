.class public final synthetic LES0;
.super LFt1;
.source "SourceFile"


# static fields
.field public static final b:LES0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LES0;

    invoke-direct {v0}, LES0;-><init>()V

    sput-object v0, LES0;->b:LES0;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    const-string v0, "getRemoteLoggingParams()Lcom/onesignal/core/internal/config/RemoteLoggingConfigModel;"

    const/4 v1, 0x0

    const-class v2, LoD;

    const-string v3, "remoteLoggingParams"

    invoke-direct {p0, v2, v3, v0, v1}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getRemoteLoggingParams()LFG1;

    move-result-object p1

    return-object p1
.end method
