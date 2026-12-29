.class public final LUF;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LUF;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LUF;

    invoke-direct {v0}, LUF;-><init>()V

    sput-object v0, LUF;->i:LUF;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LYo0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Lcom/onesignal/core/internal/application/impl/a;->m:Lcom/onesignal/core/internal/application/impl/a$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lcom/onesignal/core/internal/application/impl/a;->n:Lcom/onesignal/core/internal/application/impl/a;

    if-nez p1, :cond_0

    new-instance p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-direct {p1}, Lcom/onesignal/core/internal/application/impl/a;-><init>()V

    :cond_0
    return-object p1
.end method
