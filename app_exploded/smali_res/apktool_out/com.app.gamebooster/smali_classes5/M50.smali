.class public final LM50;
.super LhI0;
.source "SourceFile"


# static fields
.field public static final f:LM50;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LM50;

    new-instance v1, LyR0;

    const-string v2, "FallbackBuiltIns"

    invoke-direct {v1, v2}, LyR0;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, LhI0;-><init>(LyR0;)V

    invoke-virtual {v0}, LhI0;->c()V

    sput-object v0, LM50;->f:LM50;

    return-void
.end method


# virtual methods
.method public final bridge synthetic q()Lpo1;
    .locals 1

    sget-object v0, LW81;->h:LW81;

    return-object v0
.end method
