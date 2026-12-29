.class public final LPf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LPf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LPf1;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LPf1;->d:LPf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p3

    const/4 p4, 0x1

    invoke-virtual {p1, p4}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function2;

    invoke-interface {p2, p3, p1}, Lyh;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method
