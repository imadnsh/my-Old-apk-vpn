.class public final LRi2;
.super LAv1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRi2$a;
    }
.end annotation


# static fields
.field public static final d:LRi2$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LRi2$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LRi2$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LRi2;->d:LRi2$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    sget-object v0, LRi2;->d:LRi2$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lx22;

    invoke-direct {v0}, Lx22;-><init>()V

    const-string v1, ""

    invoke-virtual {v0, v1}, LQ01;->z(Ljava/lang/String;)V

    sget-object v2, LL22;->PUSH:LL22;

    invoke-virtual {v0, v2}, Lx22;->T(LL22;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lx22;->P(Z)V

    const-string v2, "address"

    const/16 v3, 0xc

    invoke-static {v0, v2, v1, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-direct {p0, v0}, LAv1;-><init>(Lx22;)V

    return-void
.end method
