.class public abstract LHP1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LR71;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LHP1;->a:LYC;

    return-void
.end method
