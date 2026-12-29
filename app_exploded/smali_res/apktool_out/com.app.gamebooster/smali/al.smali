.class public abstract Lal;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;

.field public static final b:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly2;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lal;->a:LYC;

    sget-object v0, Lhh;->c:Lhh;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lal;->b:LYC;

    return-void
.end method
