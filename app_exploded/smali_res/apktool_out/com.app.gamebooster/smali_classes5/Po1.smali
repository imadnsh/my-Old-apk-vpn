.class public abstract LPo1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;

.field public static final b:LOo1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LR71;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LPo1;->a:LD02;

    new-instance v0, LOo1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LPo1;->b:LOo1;

    return-void
.end method
