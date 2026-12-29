.class public abstract LoJ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;

.field public static final b:LcJ1;

.field public static final c:LcJ1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LR71;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LoJ1;->a:LD02;

    new-instance v0, LcJ1;

    const v1, 0x3e23d70a    # 0.16f

    const v2, 0x3e75c28f    # 0.24f

    const v3, 0x3da3d70a    # 0.08f

    invoke-direct {v0, v1, v2, v3, v2}, LcJ1;-><init>(FFFF)V

    sput-object v0, LoJ1;->b:LcJ1;

    new-instance v0, LcJ1;

    const v1, 0x3df5c28f    # 0.12f

    const v2, 0x3d23d70a    # 0.04f

    invoke-direct {v0, v3, v1, v2, v1}, LcJ1;-><init>(FFFF)V

    sput-object v0, LoJ1;->c:LcJ1;

    return-void
.end method
