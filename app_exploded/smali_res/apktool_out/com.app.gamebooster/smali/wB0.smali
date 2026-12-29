.class public final LwB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# static fields
.field public static final c:LvB0;

.field public static final d:LvB0;


# instance fields
.field public final a:LiV1;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LvB0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LvB0;-><init>(I)V

    sput-object v0, LwB0;->c:LvB0;

    new-instance v0, LvB0;

    invoke-direct {v0, v1}, LvB0;-><init>(I)V

    sput-object v0, LwB0;->d:LvB0;

    return-void
.end method

.method public constructor <init>(LiV1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwB0;->a:LiV1;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, LwB0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method


# virtual methods
.method public final a(LiV1;LTi0;LRg2;LuB0;Z)Lpf2;
    .locals 7

    invoke-interface {p4}, LuB0;->value()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v0

    invoke-virtual {p1, v0}, LiV1;->h(LRg2;)LPc1;

    move-result-object p1

    invoke-interface {p1}, LPc1;->w()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p4}, LuB0;->nullSafe()Z

    move-result v6

    instance-of p4, p1, Lpf2;

    if-eqz p4, :cond_0

    check-cast p1, Lpf2;

    goto/16 :goto_4

    :cond_0
    instance-of p4, p1, Lqf2;

    if-eqz p4, :cond_2

    check-cast p1, Lqf2;

    if-eqz p5, :cond_1

    invoke-virtual {p3}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p4

    iget-object p5, p0, LwB0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p5, p4, p1}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lqf2;

    if-eqz p4, :cond_1

    move-object p1, p4

    :cond_1
    invoke-interface {p1, p2, p3}, Lqf2;->create(LTi0;LRg2;)Lpf2;

    move-result-object p1

    goto :goto_4

    :cond_2
    instance-of p4, p1, LsC0;

    if-nez p4, :cond_4

    instance-of v0, p1, LMB0;

    if-eqz v0, :cond_3

    goto :goto_0

    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance p4, Ljava/lang/StringBuilder;

    const-string p5, "Invalid attempt to bind an instance of "

    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " as a @JsonAdapter for "

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, LRg2;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    :goto_0
    const/4 v0, 0x0

    if-eqz p4, :cond_5

    move-object p4, p1

    check-cast p4, LsC0;

    move-object v1, p4

    goto :goto_1

    :cond_5
    move-object v1, v0

    :goto_1
    instance-of p4, p1, LMB0;

    if-eqz p4, :cond_6

    move-object v0, p1

    check-cast v0, LMB0;

    :cond_6
    move-object v2, v0

    if-eqz p5, :cond_7

    sget-object p1, LwB0;->c:LvB0;

    :goto_2
    move-object v5, p1

    goto :goto_3

    :cond_7
    sget-object p1, LwB0;->d:LvB0;

    goto :goto_2

    :goto_3
    new-instance v0, LDe2;

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v6}, LDe2;-><init>(LsC0;LMB0;LTi0;LRg2;Lqf2;Z)V

    const/4 v6, 0x0

    move-object p1, v0

    :goto_4
    if-eqz p1, :cond_8

    if-eqz v6, :cond_8

    invoke-virtual {p1}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    :cond_8
    return-object p1
.end method

.method public final create(LTi0;LRg2;)Lpf2;
    .locals 7

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v0

    const-class v1, LuB0;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LuB0;

    if-nez v5, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v2, p0, LwB0;->a:LiV1;

    const/4 v6, 0x1

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    invoke-virtual/range {v1 .. v6}, LwB0;->a(LiV1;LTi0;LRg2;LuB0;Z)Lpf2;

    move-result-object p1

    return-object p1
.end method
