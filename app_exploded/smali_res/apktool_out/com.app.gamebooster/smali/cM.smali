.class public final LcM;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LfS0;->WARN:LfS0;

    const-string v1, "value"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, LPS0;->g:LfS0;

    sget-object v0, LfS0;->NONE:LfS0;

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, LPS0;->h:LfS0;

    return-void
.end method
