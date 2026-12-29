.class public final Ldf0;
.super Lgf0;
.source "SourceFile"


# static fields
.field public static final c:Ldf0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ldf0;

    sget-object v1, LGZ1;->i:LRc0;

    const-string v2, "KFunction"

    invoke-direct {v0, v1, v2}, Lgf0;-><init>(LRc0;Ljava/lang/String;)V

    sput-object v0, Ldf0;->c:Ldf0;

    return-void
.end method
