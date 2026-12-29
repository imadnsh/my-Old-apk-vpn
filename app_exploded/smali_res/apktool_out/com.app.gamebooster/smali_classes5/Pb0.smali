.class public final LPb0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LOb0;


# instance fields
.field public final a:LHS;

.field public final b:LuF;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LOb0;

    sget-object v1, LLG;->a:LLG;

    invoke-direct {v0, v1}, Lr0;-><init>(LGG;)V

    sput-object v0, LPb0;->c:LOb0;

    return-void
.end method

.method public constructor <init>(LHS;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPb0;->a:LHS;

    sget-object p1, LPb0;->c:LOb0;

    sget-object v0, LHU;->a:Lqj0;

    invoke-interface {p1, v0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    sget-object v0, Lp00;->a:Lp00;

    invoke-interface {p1, v0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    new-instance v0, Lk32;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LaB0;-><init>(LZA0;)V

    invoke-interface {p1, v0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, LPb0;->b:LuF;

    return-void
.end method
