.class public final Lzh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:Lzh2;

.field public static final b:Low0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lzh2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lzh2;->a:Lzh2;

    const-string v0, "kotlin.UByte"

    sget-object v1, Lhs;->a:Lhs;

    invoke-static {v1, v0}, LQF0;->a(LyF0;Ljava/lang/String;)Low0;

    move-result-object v0

    sput-object v0, Lzh2;->b:Low0;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lzh2;->b:Low0;

    invoke-interface {p1, v0}, LGM;->k(LAQ1;)LGM;

    move-result-object p1

    invoke-interface {p1}, LGM;->E()B

    move-result p1

    new-instance v0, Lvh2;

    invoke-direct {v0, p1}, Lvh2;-><init>(B)V

    return-object v0
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lzh2;->b:Low0;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lvh2;

    iget-byte p2, p2, Lvh2;->a:B

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lzh2;->b:Low0;

    invoke-interface {p1, v0}, LI00;->i(LAQ1;)LI00;

    move-result-object p1

    invoke-interface {p1, p2}, LI00;->h(B)V

    return-void
.end method
