.class public final Lcw;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:Lcw;

.field public static final b:LVr1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcw;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcw;->a:Lcw;

    new-instance v0, LVr1;

    const-string v1, "kotlin.Char"

    sget-object v2, LQr1;->h:LQr1;

    invoke-direct {v0, v1, v2}, LVr1;-><init>(Ljava/lang/String;LRr1;)V

    sput-object v0, Lcw;->b:LVr1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LGM;->v()C

    move-result p1

    invoke-static {p1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcw;->b:LVr1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/lang/Character;

    invoke-virtual {p2}, Ljava/lang/Character;->charValue()C

    move-result p2

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p2}, LI00;->A(C)V

    return-void
.end method
