.class public abstract LTx0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQC;->I:LQC;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    sget-object v0, LQC;->J:LQC;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LTx0;->a:LD02;

    return-void
.end method
