.class public abstract LHQ0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lmj0;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Lmj0;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LHQ0;->a:LYC;

    return-void
.end method
