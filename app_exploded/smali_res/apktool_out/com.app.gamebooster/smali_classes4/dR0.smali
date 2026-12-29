.class public final LdR0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LdR0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LdR0;

    invoke-direct {v0}, LdR0;-><init>()V

    sput-object v0, LdR0;->i:LdR0;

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
    .locals 2

    check-cast p1, LZQ0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LUQ0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LUQ0;-><init>(LZQ0;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
