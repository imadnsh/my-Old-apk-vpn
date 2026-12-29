.class public final Lqf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lqf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lqf1;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lqf1;->d:Lqf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lkotlin/jvm/functions/Function1;

    const/4 p3, 0x1

    invoke-virtual {p1, p3}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEC;

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
