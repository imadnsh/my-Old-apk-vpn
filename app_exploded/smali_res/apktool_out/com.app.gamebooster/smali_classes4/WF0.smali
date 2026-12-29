.class public abstract LWF0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lty2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LVF0;->b:LVF0;

    new-instance v0, LZ81;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    new-instance v1, Lty2;

    invoke-direct {v1, v0}, Lty2;-><init>(Ljava/lang/Object;)V

    sput-object v1, LWF0;->a:Lty2;

    return-void
.end method
