.class public final synthetic LFS0;
.super LL31;
.source "SourceFile"


# static fields
.field public static final b:LFS0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LFS0;

    invoke-direct {v0}, LFS0;-><init>()V

    sput-object v0, LFS0;->b:LFS0;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    const-string v0, "getPushSubscriptionId()Ljava/lang/String;"

    const/4 v1, 0x0

    const-class v2, LoD;

    const-string v3, "pushSubscriptionId"

    invoke-direct {p0, v2, v3, v0, v1}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LoD;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, LoD;->L(Ljava/lang/String;)V

    return-void
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
