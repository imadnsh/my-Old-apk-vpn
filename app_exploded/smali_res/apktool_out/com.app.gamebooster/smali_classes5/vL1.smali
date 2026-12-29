.class public abstract LvL1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LR71;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LvL1;->a:LD02;

    return-void
.end method
