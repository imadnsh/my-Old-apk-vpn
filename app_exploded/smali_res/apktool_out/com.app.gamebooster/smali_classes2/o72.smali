.class public abstract Lo72;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;

.field public static final b:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZQ1;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LZQ1;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lo72;->a:LYC;

    new-instance v0, LZQ1;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LZQ1;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lo72;->b:LYC;

    return-void
.end method
