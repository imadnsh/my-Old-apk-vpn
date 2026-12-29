.class public final LAe1$b$e;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAe1$b;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LAe1$b;


# direct methods
.method public constructor <init>(LAe1$b;)V
    .locals 0

    iput-object p1, p0, LAe1$b$e;->i:LAe1$b;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v0

    iget-object v1, p0, LAe1$b$e;->i:LAe1$b;

    iget-object v1, v1, LAe1$b;->e:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKG;

    invoke-static {v0, v1}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    return-object v0
.end method
