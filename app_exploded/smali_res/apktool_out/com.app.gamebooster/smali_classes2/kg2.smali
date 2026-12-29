.class public abstract Lkg2;
.super LOg2;
.source "SourceFile"


# static fields
.field public static final b:Lyj1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lyj1;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lyj1;-><init>(I)V

    sput-object v0, Lkg2;->b:Lyj1;

    return-void
.end method


# virtual methods
.method public final d(LtI0;)LIg2;
    .locals 0

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object p1

    invoke-virtual {p0, p1}, Lkg2;->g(Lig2;)LIg2;

    move-result-object p1

    return-object p1
.end method

.method public abstract g(Lig2;)LIg2;
.end method
