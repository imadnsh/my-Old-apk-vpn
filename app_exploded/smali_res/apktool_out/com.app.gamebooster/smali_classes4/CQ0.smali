.class public abstract LCQ0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lmj0;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Lmj0;-><init>(I)V

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LCQ0;->a:LD02;

    return-void
.end method
