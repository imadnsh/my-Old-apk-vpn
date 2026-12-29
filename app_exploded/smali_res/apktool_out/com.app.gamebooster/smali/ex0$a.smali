.class public final Lex0$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lex0;-><init>(LCo0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:Lex0;


# direct methods
.method public constructor <init>(Lex0;)V
    .locals 0

    iput-object p1, p0, Lex0$a;->i:Lex0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lex0$a;->i:Lex0;

    iget-object v1, v0, Lex0;->a:LCo0;

    const-string v2, "PREFS_OS_INSTALL_ID"

    invoke-static {v2, v1}, LGa2;->S(Ljava/lang/String;LCo0;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v1}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    iget-object v0, v0, Lex0;->a:LCo0;

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    check-cast v0, Llr1;

    const-string v4, "OneSignal"

    invoke-virtual {v0, v3, v4, v2}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method
